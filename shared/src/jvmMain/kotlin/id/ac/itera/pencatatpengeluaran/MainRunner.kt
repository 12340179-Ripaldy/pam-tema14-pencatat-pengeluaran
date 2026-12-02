package id.ac.itera.pencatatpengeluaran

import id.ac.itera.pencatatpengeluaran.data.SumberPengeluaranPalsu
import id.ac.itera.pencatatpengeluaran.model.ringkas
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {
    val sumber = SumberPengeluaranPalsu()

    println("=== Uji suspend fun ambil(1) ===")
    val hasilAmbil = sumber.ambil(1)
    println(hasilAmbil.ringkas())

    println("\n=== Uji Flow pantau(1) ===")
    sumber.pantau(1).collect { pengeluaran ->
        println(pengeluaran.ringkas())
    }
}
