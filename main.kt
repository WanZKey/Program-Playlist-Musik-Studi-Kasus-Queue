data class Lagu(
    val judul: String,
    val penyanyi: String
)

class PlaylistQueue {

    private val queue = mutableListOf<Lagu>()
    private val riwayatLagu = mutableListOf<Lagu>()

    private var sedangDiputar: Lagu? = null

    fun enqueue(lagu: Lagu) {
        queue.add(lagu)
        println("\nLagu berhasil ditambahkan ke playlist.")
    }

    fun dequeue() {
        if (queue.isEmpty()) {
            println("\nPlaylist kosong.")
            return
        }

        sedangDiputar = queue.removeAt(0)
        riwayatLagu.add(sedangDiputar!!)

        println("\nSedang Memutar")
        println("Judul    : ${sedangDiputar?.judul}")
        println("Penyanyi : ${sedangDiputar?.penyanyi}")
    }

    fun peek(): Lagu? {
        return queue.firstOrNull()
    }

    fun tampilkanPlaylist() {
        if (queue.isEmpty()) {
            println("\nPlaylist kosong.")
            return
        }

        println("\n====================================")
        println("          DAFTAR PLAYLIST")
        println("====================================")

        queue.forEachIndexed { index, lagu ->
            println("${index + 1}. ${lagu.judul} - ${lagu.penyanyi}")
        }

        println("------------------------------------")
        println("Total Lagu : ${queue.size}")
    }

    fun tampilkanRiwayatLagu() {
        if (riwayatLagu.isEmpty()) {
            println("\nBelum ada lagu yang diputar.")
            return
        }

        println("\n====================================")
        println("       RIWAYAT LAGU TELAH DIPUTAR")
        println("====================================")

        riwayatLagu.forEachIndexed { index, lagu ->
            println("${index + 1}. ${lagu.judul} - ${lagu.penyanyi}")
        }

        println("------------------------------------")
        println("Total Lagu Diputar : ${riwayatLagu.size}")
    }

    fun tampilkanStatus() {
        println("\n====================================")
        println("          STATUS PLAYLIST")
        println("====================================")

        println("\nSedang Diputar")

        if (sedangDiputar != null) {
            println("${sedangDiputar!!.judul} - ${sedangDiputar!!.penyanyi}")
        } else {
            println("Belum ada lagu yang diputar")
        }

        println("\nLagu Selanjutnya")

        val laguSelanjutnya = peek()

        if (laguSelanjutnya != null) {
            println("${laguSelanjutnya.judul} - ${laguSelanjutnya.penyanyi}")
        } else {
            println("Tidak ada lagu berikutnya")
        }

        println("\nJumlah Lagu Dalam Playlist : ${queue.size}")
        println("Jumlah Lagu Sudah Diputar : ${riwayatLagu.size}")
    }
}

fun pause() {
    print("\nTekan ENTER untuk melanjutkan...")
    readLine()
}

fun main() {
    val playlist = PlaylistQueue()

    while (true) {
        println("\n====================================")
        println("        PROGRAM PLAYLIST MUSIK")
        println("====================================")

        println("1. Tambah Lagu ke Playlist")
        println("2. Putar Lagu Berikutnya")
        println("3. Tampilkan Isi Playlist")
        println("4. Lihat Status Playlist")
        println("5. Lihat Riwayat Playlist")
        println("6. Menghentikan Program")

        print("\nPilih Menu : ")

        when (readLine()?.toIntOrNull()) {
            1 -> {
                print("\nJudul Lagu    : ")
                val judul = readLine() ?: ""

                print("Nama Penyanyi : ")
                val penyanyi = readLine() ?: ""

                playlist.enqueue(
                    Lagu(
                        judul = judul,
                        penyanyi = penyanyi
                    )
                )

                pause()
            }

            2 -> {
                playlist.dequeue()
                pause()
            }

            3 -> {
                playlist.tampilkanPlaylist()
                pause()
            }

            4 -> {
                playlist.tampilkanStatus()
                pause()
            }

            5 -> {
                playlist.tampilkanRiwayatLagu()
                pause()
            }

            6 -> {
                println("\nProgram telah selesai.")
                break
            }

            else -> {
                println("\nMenu tidak valid, Pilih Opsi 1-6.")
                pause()
            }
        }
    }
}
