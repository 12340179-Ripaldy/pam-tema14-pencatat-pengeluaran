package id.ac.itera.pencatatpengeluaran.model

sealed class StatusPengeluaran {
    data object Draf : StatusPengeluaran()
    data class Tercatat(val metodeBayar: String) : StatusPengeluaran()
    data class Dibatalkan(val alasan: String) : StatusPengeluaran()
}

fun StatusPengeluaran.label(): String = when (this) {
    StatusPengeluaran.Draf -> "Draf"
    is StatusPengeluaran.Tercatat -> "Tercatat ($metodeBayar)"
    is StatusPengeluaran.Dibatalkan -> "Dibatalkan: $alasan"
}
