package id.ac.itera.pencatatpengeluaran

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import id.ac.itera.pencatatpengeluaran.data.PenyimpananPengeluaran
import id.ac.itera.pencatatpengeluaran.ui.FormPengeluaranScreen
import id.ac.itera.pencatatpengeluaran.ui.LayarDaftarPengeluaran

@Composable
@Preview
fun App() {
    MaterialTheme {
        var tampilForm by remember { mutableStateOf(false) }
        val daftar by PenyimpananPengeluaran.daftar.collectAsState()

        if (tampilForm) {
            FormPengeluaranScreen(
                onKembali = { tampilForm = false }
            )
        } else {
            LayarDaftarPengeluaran(
                semua = daftar,
                onTambah = { tampilForm = true }
            )
        }
    }
}
