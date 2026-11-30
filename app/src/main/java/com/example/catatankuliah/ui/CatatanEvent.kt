package com.example.catatankuliah.ui

/**
 * Sealed interface yang merepresentasikan interaksi / tindakan (Event) pengguna pada antarmuka.
 * Mengikuti arsitektur MVI (Model-View-Intent).
 */
sealed interface CatatanEvent {
    /** Event ketika judul target/project berubah */
    data class JudulBerubah(val nilai: String) : CatatanEvent

    /** Event ketika kategori target/project berubah */
    data class KategoriBerubah(val nilai: String) : CatatanEvent

    /** Event ketika tenggat waktu / prioritas berubah */
    data class TenggatBerubah(val nilai: String) : CatatanEvent

    /** Event ketika isi/deskripsi target/project berubah */
    data class IsiBerubah(val nilai: String) : CatatanEvent

    /** Event ketika tombol simpan ditekan */
    data object Simpan : CatatanEvent

    /** Event ketika tombol hapus pada item feed ditekan */
    data class Hapus(val id: Int) : CatatanEvent
}
