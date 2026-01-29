package com.example.ucp2.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ucp2.repositori.RepositoriMobil
import com.example.ucp2.room.Mobil
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

// Data class untuk menampung gabungan state
data class DetailUiState(
    val tipe: DetailTipe = DetailTipe(),
    val daftarMobil: List<Mobil> = emptyList()
)

class DetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val repository: RepositoriMobil
) : ViewModel() {

    // Get tipeId from savedStateHandle with key "tipeId"
    private val tipeId: Int = checkNotNull(savedStateHandle["tipeId"])

    // Menggabungkan dua Flow (Tipe dan List<Mobil>) menjadi satu StateFlow<DetailUiState>
    val uiState: StateFlow<DetailUiState> =
        combine(
            repository.getTipeStream(tipeId),
            repository.getAllMobilFromTipe(tipeId)
        ) { tipe, daftarMobil ->
            if (tipe != null) {
                DetailUiState(
                    tipe = tipe.toDetailTipe(),
                    daftarMobil = daftarMobil
                )
            } else {
                DetailUiState()
            }
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(TIMEOUT_MILLIS),
            initialValue = DetailUiState()
        )

    suspend fun deleteTipe() {
        uiState.value.tipe.toTipe().let {
            if(it.id != 0){
                repository.deleteTipe(it)
            }
        }
    }

    companion object {
        private const val TIMEOUT_MILLIS = 5_000L
    }
}