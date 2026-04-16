package com.hluhovska.lab1_test

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Lab1test",
    ) {
        App()
    }
}