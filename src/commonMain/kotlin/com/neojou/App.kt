package com.neojou

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier


private val TAG = "APP"

@Composable
fun App() {
    remember {
        SystemSettings.initOnce()
        MyLog.add("Enter", TAG, LogLevel.DEBUG)
        true
    }

    MaterialTheme {
        TicTacToeGame(modifier = Modifier.fillMaxSize())
    }
}
