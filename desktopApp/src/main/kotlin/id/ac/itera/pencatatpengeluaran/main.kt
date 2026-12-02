package id.ac.itera.pencatatpengeluaran

import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Pencatat Pengeluaran Mahasiswa",
        state = rememberWindowState(width = 440.dp, height = 700.dp)
    ) {
        App()
    }
}
