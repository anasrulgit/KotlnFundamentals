package com.example.kotlinfundamentals

class Song(
    val title: String,
    val artist: String,
    val yearPublished: Int,
    var playCount: Int
) {
    val isPopular: Boolean
        get() = playCount >= 1000

    fun printDescription() {
        println("\"$title\", dibawakan oleh $artist, dirilis pada tahun $yearPublished.")
    }
}

fun main() {
    val song1 = Song("is it the answer", "Reality Club", 2016, 1500000)
    val song2 = Song("Animal instinc", "The Cranberies", 2018, 800)
    val song3 = Song("Hotel California", "Eagles", 1976, 2000000)
    val song4 = Song("Baru Rilis", "Artis Baru", 2023, 50)

    song1.printDescription()
    println("Populer: ${song1.isPopular}")

    println()

    song2.printDescription()
    println("Populer: ${song2.isPopular}")

    println()

    song3.printDescription()
    println("Populer: ${song3.isPopular}")

    println()

    song4.printDescription()
    println("Populer: ${song4.isPopular}")

    println("\nMemperbarui jumlah pemutaran untuk ${song4.title}...")
    song4.playCount = 1200
    println("Populer sekarang: ${song4.isPopular}")
}
