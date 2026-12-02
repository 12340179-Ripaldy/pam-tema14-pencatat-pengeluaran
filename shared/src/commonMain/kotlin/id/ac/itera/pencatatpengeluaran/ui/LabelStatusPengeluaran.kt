package id.ac.itera.pencatatpengeluaran.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import id.ac.itera.pencatatpengeluaran.model.StatusPengeluaran
import id.ac.itera.pencatatpengeluaran.model.label

@Composable
fun LabelStatusPengeluaran(status: StatusPengeluaran) {
    val (warnaLatar, warnaTeks) = when (status) {
        StatusPengeluaran.Draf -> Color(0xFFFFF3CD) to Color(0xFF7A5600)
        is StatusPengeluaran.Tercatat -> Color(0xFFD8F3DC) to Color(0xFF1B5E20)
        is StatusPengeluaran.Dibatalkan -> Color(0xFFFFDAD6) to Color(0xFF93000A)
    }

    Text(
        text = status.label(),
        style = MaterialTheme.typography.labelSmall,
        fontWeight = FontWeight.SemiBold,
        color = warnaTeks,
        modifier = Modifier
            .background(warnaLatar, RoundedCornerShape(50))
            .padding(horizontal = 10.dp, vertical = 4.dp)
    )
}
