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
    private val data = mutableListOf<Catatan>()
    private var idBerikutnya = 1

    private val _catatan = MutableStateFlow<List<Catatan>>(emptyList())
    val catatan: StateFlow<List<Catatan>> = _catatan.asStateFlow()

    /**
     * Memuat data awal dengan 4 feed target project yang menarik & terstruktur.
     */
    suspend fun muatAwal() {
        delay(600)
        if (data.isEmpty()) {
            data.add(
                Catatan(
                    id = idBerikutnya++,
                    judul = "🚀 Project Mobile App Jetpack Compose",
                    kategori = "Mobile Dev",
                    tenggat = "High Priority • Minggu 14",
                    isi = "Implementasi UI MVI Pattern, StateFlow, dan Custom Material 3 Theme untuk Aplikasi Android."
                )
            )
            data.add(
                Catatan(
                    id = idBerikutnya++,
                    judul = "💻 System Backend Microservices API",
                    kategori = "Backend Dev",
                    tenggat = "Medium Priority • Minggu 15",
                    isi = "Membangun RESTful API dengan Ktor, JWT Authentication, dan PostgreSQL Database."
                )
            )
            data.add(
                Catatan(
                    id = idBerikutnya++,
                    judul = "🎨 Desain UI/UX Dashboard Analytics",
                    kategori = "UI/UX Design",
                    tenggat = "Normal Priority • Minggu 13",
                    isi = "Membuat Design System, High-Fidelity Prototype di Figma, dan Design Tokens untuk Web & Mobile."
                )
            )
            data.add(
                Catatan(
                    id = idBerikutnya++,
                    judul = "🧠 Riset AI & Machine Learning Model",
                    kategori = "Artificial Intelligence",
                    tenggat = "High Priority • Minggu 16",
                    isi = "Eksplorasi Fine-Tuning LLM & Computer Vision untuk deteksi dan klasifikasi objek otomatis."
                )
            )
        }
        _catatan.value = data.toList()
    }

    /**
     * Menambahkan target project baru dengan 4 field lengkap.
     */
    suspend fun tambah(judul: String, kategori: String, tenggat: String, isi: String) {
        delay(300)
        val katClean = if (kategori.isBlank()) "Umum" else kategori.trim()
        val tengClean = if (tenggat.isBlank()) "Normal" else tenggat.trim()
        data.add(
            Catatan(
                id = idBerikutnya++,
                judul = judul.trim(),
                kategori = katClean,
                tenggat = tengClean,
                isi = isi.trim()
            )
        )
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
