package com.example.catatankuliah.data

/**
 * Data class yang merepresentasikan entitas Target Project & Skill Belajar.
 * Topik: DevPlan - System Tracking Target & Project Kuliah Tech.
 *
 * @property id Identifikasi unik untuk setiap item target/project.
 * @property judul Judul atau nama project/skill target.
 * @property kategori Kategori mata kuliah atau domain tech (misal: Mobile Dev, Backend, UI/UX).
 * @property tenggat Tenggat waktu atau tingkat prioritas target project.
 * @property isi Detail rincian, deskripsi, atau milestone project.
 */
data class Catatan(
    val id: Int,
    val judul: String,
    val kategori: String = "Umum",
    val tenggat: String = "Normal",
    val isi: String
)
