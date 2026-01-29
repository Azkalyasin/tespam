package com.example.ucp2.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ucp2.repositori.RepositoriMobil
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

class DetailMobilViewModel(
    savedStateHandle: SavedStateHandle,
    private val repository: RepositoriMobil
) : ViewModel() {

    // Get mobilId from savedStateHandle with key "mobilId"
    private val mobilId: Int = checkNotNull(savedStateHandle["mobilId"])

    // Menggabungkan Flow Mobil dengan Tipe untuk mendapatkan nama tipe
    val uiState: StateFlow<DetailMobilUiState> =
        repository.getMobilStream(mobilId)
            .combine(repository.getAllTipeStream()) { mobil, listTipe ->
                if (mobil != null) {
                    val tipe = listTipe.find { it.id == mobil.idTipe }
                    DetailMobilUiState(
                        detailMobil = mobil.toDetailMobil(namaTipe = tipe?.namaTipe ?: "")
                    )
                } else {
                    DetailMobilUiState()
                }
            }.stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(TIMEOUT_MILLIS),
                initialValue = DetailMobilUiState()
            )

    suspend fun deleteMobil() {
        uiState.value.detailMobil.toMobil().let {
            if (it.id != 0) {
                repository.deleteMobil(it)
            }
        }
    }

    companion object {
        private const val TIMEOUT_MILLIS = 5_000L
    }
}
