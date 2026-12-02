package id.ac.itera.pencatatpengeluaran

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
