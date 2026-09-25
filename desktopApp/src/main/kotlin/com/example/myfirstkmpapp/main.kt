package com.example.myfirstkmpapp

import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState

fun main(args: Array<String>) {
    if (args.contains("--console") || args.contains("-c")) {
        runConsoleSimulation()
    } else {
        application {
            Window(
                onCloseRequest = ::exitApplication,
                title = "News Feed Simulator - KMP Coroutines & Flow",
                state = rememberWindowState(width = 480.dp, height = 800.dp)
            ) {
                App()
            }
        }
    }
}