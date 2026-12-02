package id.ac.itera.pencatatpengeluaran

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import id.ac.itera.pencatatpengeluaran.data.daftarPengeluaranContoh
import id.ac.itera.pencatatpengeluaran.ui.LayarDaftarPengeluaran

@Composable
@Preview
fun App() {
    MaterialTheme {
        LayarDaftarPengeluaran(semua = daftarPengeluaranContoh)
    }
}
