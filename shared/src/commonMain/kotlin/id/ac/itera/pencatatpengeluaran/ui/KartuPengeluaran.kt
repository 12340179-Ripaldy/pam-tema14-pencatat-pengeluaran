package id.ac.itera.pencatatpengeluaran.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import id.ac.itera.pencatatpengeluaran.model.Pengeluaran
import id.ac.itera.pencatatpengeluaran.model.adaStruk

fun formatRupiah(nominal: Long): String {
    val angka = nominal.toString()
    val sb = StringBuilder()
    var hitung = 0
    for (i in angka.length - 1 downTo 0) {
        sb.append(angka[i])
        hitung++
        if (hitung % 3 == 0 && i != 0) {
            sb.append('.')
        }
    }
    return "Rp${sb.reverse()}"
}

@Composable
fun KartuPengeluaran(
    pengeluaran: Pengeluaran,
    ringkas: Boolean = false,
    onKlik: () -> Unit = {}
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onKlik() },
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(if (ringkas) 12.dp else 16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = pengeluaran.judul,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f).padding(end = 8.dp)
                )
                Text(
                    text = formatRupiah(pengeluaran.nominal),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            if (!ringkas) {
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "${pengeluaran.kategori.nama} • ${pengeluaran.tanggal}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    LabelStatusPengeluaran(pengeluaran.status)
                }

                if (!pengeluaran.catatan.isNullOrBlank() || pengeluaran.adaStruk()) {
                    Spacer(modifier = Modifier.height(6.dp))
                    val infoTambahan = buildList {
                        if (!pengeluaran.catatan.isNullOrBlank()) add(pengeluaran.catatan)
                        if (pengeluaran.adaStruk()) add("Struk terlampir")
                    }.joinToString(" • ")
                    Text(
                        text = infoTambahan,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.secondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}
