package com.karlabelen.rfcmultiplatform

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Generador de RFC - Karla Belén",
    ) {
        App()
    }
}