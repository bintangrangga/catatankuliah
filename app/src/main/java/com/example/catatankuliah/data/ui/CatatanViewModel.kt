package com.example.catatankuliah.data.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.catatankuliah.data.CatatanRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * CatatanViewModel bertindak sebagai pengelola logika bisnis dan state layar.
 * Menggunakan [CatatanRepository] untuk mengelola feed data Target Project & Skill Belajar.
 */
class CatatanViewModel : ViewModel() {
    private val repository = CatatanRepository()

    private val _uiState = MutableStateFlow(CatatanUiState())
    val uiState: StateFlow<CatatanUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.muatAwal()
            repository.catatan.collect { daftar ->
                _uiState.update {
                    it.copy(daftar = daftar, sedangMemuat = false)
                }
            }
        }
    }

    fun onEvent(event: CatatanEvent) {
        when (event) {
            is CatatanEvent.JudulBerubah ->
                _uiState.update { it.copy(judulInput = event.nilai, pesan = null) }
            is CatatanEvent.IsiBerubah ->
                _uiState.update { it.copy(isiInput = event.nilai, pesan = null) }
            CatatanEvent.Simpan -> simpan()
            is CatatanEvent.Hapus -> hapus(event.id)
        }
    }

    private fun simpan() {
        val sekarang = _uiState.value
        if (sekarang.judulInput.isBlank()) {
            _uiState.update { it.copy(pesan = "Judul target project tidak boleh kosong") }
            return
        }
        val judul = sekarang.judulInput.trim()
        val isi = sekarang.isiInput.trim()

        viewModelScope.launch {
            repository.tambah(judul, isi)
            _uiState.update {
                it.copy(judulInput = "", isiInput = "", pesan = "✨ Target project berhasil disimpan!")
            }
        }
    }

    private fun hapus(id: Int) {
        viewModelScope.launch {
            repository.hapus(id)
        }
    }
}
