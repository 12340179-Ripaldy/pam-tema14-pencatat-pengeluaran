package id.ac.itera.pencatatpengeluaran.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import id.ac.itera.pencatatpengeluaran.data.daftarKategoriPengeluaran

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FormPengeluaranScreen(
    vm: FormPengeluaranViewModel = viewModel { FormPengeluaranViewModel() },
    onKembali: () -> Unit = {}
) {
    val state by vm.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Tambah Pengeluaran",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Catat transaksi baru ke daftar pengeluaran aktif",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        KolomTeks(
            label = "Judul Pengeluaran",
            value = state.judul,
            onValueChange = vm::ubahJudul,
            pesanError = state.errorJudul
        )

        KolomTeks(
            label = "Nominal (Rp)",
            value = state.nominalTeks,
            onValueChange = vm::ubahNominal,
            pesanError = state.errorNominal
        )

        Text(
            text = "Kategori",
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.SemiBold
        )
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            daftarKategoriPengeluaran.forEach { kategori ->
                FilterChip(
                    selected = state.kategori.id == kategori.id,
                    onClick = { vm.pilihKategori(kategori) },
                    label = { Text(kategori.nama) }
                )
            }
        }

        KolomTeks(
            label = "Metode Pembayaran",
            value = state.metodeBayar,
            onValueChange = vm::ubahMetodeBayar
        )

        KolomTeks(
            label = "Catatan (opsional)",
            value = state.catatan,
            onValueChange = vm::ubahCatatan
        )

        Spacer(modifier = Modifier.height(4.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedButton(
                onClick = onKembali,
                modifier = Modifier.weight(1f)
            ) {
                Text("Kembali")
            }
            OutlinedButton(
                onClick = vm::kosongkan,
                modifier = Modifier.weight(1f)
            ) {
                Text("Kosongkan")
            }
        }

        Button(
            onClick = { vm.simpan(onSelesai = onKembali) },
            enabled = state.bisaSimpan,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (state.sedangMenyimpan) "Menyimpan..." else "Simpan Pengeluaran")
        }

        state.pesan?.let {
            Text(
                text = it,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}
