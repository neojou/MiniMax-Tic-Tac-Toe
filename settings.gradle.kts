pluginManagement {
    repositories {
        gradlePluginPortal()
        google()
        mavenCentral()
        maven("https://maven.pkg.jetbrains.space/public/p/compose/dev")
    }
}

dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven("https://maven.pkg.jetbrains.space/public/p/compose/dev")
    }
}

rootProject.name = "MiniMax-Tic-Tac-Toe"  // 設定根專案名稱

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "0.8.0"
}