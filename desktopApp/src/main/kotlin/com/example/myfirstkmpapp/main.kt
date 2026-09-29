package com.example.myfirstkmpapp

import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.WindowState
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "My Profile App",
        state = WindowState(width = 420.dp, height = 820.dp),
    ) {
        App()
    }
}