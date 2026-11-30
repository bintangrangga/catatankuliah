package com.example.catatankuliah.data.ui

import com.example.catatankuliah.data.Catatan

/**
 * Data class yang menyimpan keadaan (State) UI untuk layar Target & Project Tracker.
 * 
 * @property daftar Daftar objek [Catatan] (Feed Target & Project).
 * @property judulInput Nilai teks input Judul Target/Project.
 * @property isiInput Nilai teks input Deskripsi/Milestone.
 * @property sedangMemuat Status apakah aplikasi sedang memuat data awal.
 * @property pesan Pesan umpan balik (feedback/status/error) bagi pengguna.
 */
data class CatatanUiState(
    val daftar: List<Catatan> = emptyList(),
    val judulInput: String = "",
    val isiInput: String = "",
    val sedangMemuat: Boolean = true,
    val pesan: String? = null
)
