package com.example.catatankuliah.data.ui

/**
 * Sealed interface yang merepresentasikan interaksi / tindakan (Event) pengguna pada antarmuka.
 * Mengikuti arsitektur MVI (Model-View-Intent).
 */
sealed interface CatatanEvent {
    /** Event ketika judul target/project berubah */
    data class JudulBerubah(val nilai: String) : CatatanEvent
    
    /** Event ketika isi/deskripsi target/project berubah */
    data class IsiBerubah(val nilai: String) : CatatanEvent
    
    /** Event ketika tombol simpan ditekan */
    data object Simpan : CatatanEvent
    
    /** Event ketika tombol hapus pada item feed ditekan */
    data class Hapus(val id: Int) : CatatanEvent
}
