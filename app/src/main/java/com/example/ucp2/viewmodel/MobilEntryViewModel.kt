package com.example.ucp2.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ucp2.repositori.RepositoriMobil
import com.example.ucp2.room.Mobil
import com.example.ucp2.room.Tipe
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

data class MobilUiState(
    val namaModel: String = "",
    val merek: String = "",
    val tahun: String = "",
    val tanggal: String = "",
    val idTipe: Int = 0,
    val isEntryValid: Boolean = false
)

class MobilEntryViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoriMobil: RepositoriMobil
) : ViewModel() {

    var uiState by mutableStateOf(MobilUiState())
        private set

    // Flow untuk mendapatkan semua tipe yang tersedia
    val listTipe: StateFlow<List<Tipe>> = repositoriMobil.getAllTipeStream()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun updateUiState(newUiState: MobilUiState) {
        uiState = newUiState.copy(
            isEntryValid = validateInput(newUiState)
        )
    }

    private fun validateInput(uiState: MobilUiState = this.uiState): Boolean {
        return with(uiState) {
            namaModel.isNotBlank() && 
            merek.isNotBlank() && 
            tahun.isNotBlank() && 
            tanggal.isNotBlank() &&
            idTipe != 0 // Pastikan tipe sudah dipilih
        }
    }

    suspend fun saveMobil() {
        if (validateInput()) {
            repositoriMobil.insertMobil(
                Mobil(
                    idTipe = uiState.idTipe,
                    namaModel = uiState.namaModel,
                    merek = uiState.merek,
                    tahun = uiState.tahun,
                    tanggal = uiState.tanggal
                )
            )
        }
    }
}
