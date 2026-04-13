package com.meuprojeto.at1_lddm

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "at1_lddm",
    ) {
        App()
    }
}