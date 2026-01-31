package com.neojou

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import kotlin.random.Random
import kotlinx.coroutines.launch
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.delay

private val TAG = "TicTacToeGame"

@Composable
fun TicTacToeGame(modifier: Modifier = Modifier) {

    var state by remember { mutableStateOf(GameState()) }
    var gameCount by remember { mutableStateOf(0) }  // 追蹤學習場數

    val aiPlayer = remember { RandomAIPlayer() }

    // NEW: coroutine scope (非阻塞 self-play)
    val scope = rememberCoroutineScope()

    /*
     *
     */
    fun newGame() {
        // 新增：隨機決定誰先手 (1=O 人先, 2=X AI 先)
        val initialState = TicTacToeEngine.createInitialState(randomFirst = true)
        state = initialState

        aiPlayer.resetForGame()

        // 如果 AI 先手 (turn==2)，立即讓 AI 下第一步
        if (initialState.turn == 2) {
            val aiFirstUpdate = TicTacToeEngine.aiFirstMove(initialState, aiPlayer)
            state = aiFirstUpdate.state
            aiFirstUpdate.logs.forEach { MyLog.add(TAG,it, LogLevel.DEBUG) }
        }
    }

    fun onCellClick(pos: Int) {
        val update = TicTacToeEngine.onCellClick(state, pos, aiPlayer)
        update.logs.forEach { MyLog.add(TAG, it, LogLevel.DEBUG) }
        state = update.state

        if (state.gameOver) {
            aiPlayer.refine(state.iGameResult)

            scope.launch {
                delay(3000)
                newGame()
            }
        }
    }

    TicTacToeScreen(
        board = state.board,
        modifier = modifier,
        onCellClick = ::onCellClick,
    )
}