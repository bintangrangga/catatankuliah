package com.example.catatankuliah.data

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * CatatanRepository bertindak sebagai Single Source of Truth untuk fitur Target Project & Skill.
 * Menyimpan data in-memory dan menyediakan 4 feed awal bertema Target Project Tech & Skill Belajar.
 */
class CatatanRepository {
    // Penyimpanan internal daftar target/project
    private val data = mutableListOf<Catatan>()

    // Penghitung ID otomatis
    private var idBerikutnya = 1

    // StateFlow internal untuk perubahan data
    private val _catatan = MutableStateFlow<List<Catatan>>(emptyList())

    // StateFlow publik
    val catatan: StateFlow<List<Catatan>> = _catatan.asStateFlow()

    /**
     * Memuat data awal dengan 4 feed target project yang menarik & terstruktur.
     */
    suspend fun muatAwal() {
        delay(600) // Simulasi jeda I/O
        if (data.isEmpty()) {
            data.add(
                Catatan(
                    id = idBerikutnya++,
                    judul = "🚀 Project Mobile App Jetpack Compose",
                    isi = "Implementasi UI MVI Pattern, StateFlow, dan Custom Material 3 Theme untuk Aplikasi Android."
                )
            )
            data.add(
                Catatan(
                    id = idBerikutnya++,
                    judul = "💻 System Backend Microservices API",
                    isi = "Membangun RESTful API dengan Ktor, JWT Authentication, dan PostgreSQL Database."
                )
            )
            data.add(
                Catatan(
                    id = idBerikutnya++,
                    judul = "🎨 Desain UI/UX Dashboard Analytics",
                    isi = "Membuat Design System, High-Fidelity Prototype di Figma, dan Design Tokens untuk Web & Mobile."
                )
            )
            data.add(
                Catatan(
                    id = idBerikutnya++,
                    judul = "🧠 Riset AI & Machine Learning Model",
                    isi = "Eksplorasi Fine-Tuning LLM & Computer Vision untuk deteksi dan klasifikasi objek otomatis."
                )
            )
        }
        _catatan.value = data.toList()
    }

    /**
     * Menambahkan target project baru ke dalam repositori.
     */
    suspend fun tambah(judul: String, isi: String) {
        delay(300)
        data.add(Catatan(id = idBerikutnya++, judul = judul, isi = isi))
        _catatan.value = data.toList()
    }

    /**
     * Menghapus target project berdasarkan ID.
     */
    suspend fun hapus(id: Int) {
        delay(200)
        data.removeAll { it.id == id }
        _catatan.value = data.toList()
    }
}
