package com.example.ucp2.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ucp2.repositori.RepositoriMobil
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class EditViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoriMobil: RepositoriMobil
) : ViewModel() {

    var uiStateTipe by mutableStateOf(UIStateTipe())
        private set

    // Get tipeId from savedStateHandle with key "tipeId"
    private val idTipe: Int = checkNotNull(savedStateHandle["tipeId"])

    init {
        viewModelScope.launch {
            uiStateTipe = repositoriMobil.getTipeStream(idTipe)
                .filterNotNull()
                .first()
                .toUiStateTipe(true)
        }
    }

    fun updateUIState(detailTipe: DetailTipe) {
        uiStateTipe =
            uiStateTipe.copy(
                detailTipe = detailTipe,
                isEntryValid = validasiInput(detailTipe)
            )
    }

    private fun validasiInput(uiState: DetailTipe = uiStateTipe.detailTipe): Boolean {
        return with(uiState) {
            namaTipe.isNotBlank()
        }
    }

    suspend fun updateTipe() {
        if (validasiInput(uiStateTipe.detailTipe)) {
            repositoriMobil.updateTipe(uiStateTipe.detailTipe.toTipe())
        }
    }
}