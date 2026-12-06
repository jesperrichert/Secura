package zip.jespersen.secura

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Secura",
    ) {
        App()
    }
}
