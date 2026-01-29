package com.example.ucp2.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.ucp2.repositori.RepositoriMobil

class EntryViewModel(private val repositoriMobil: RepositoriMobil): ViewModel() {

    var uiStateTipe by mutableStateOf(UIStateTipe())
        private set

    private fun validasiInput(
        uiState: DetailTipe = uiStateTipe.detailTipe
    ): Boolean {
        return with(uiState) {
            namaTipe.isNotBlank()
        }
    }

    fun updateUiState(detailTipe: DetailTipe) {
        uiStateTipe = UIStateTipe(
            detailTipe = detailTipe,
            isEntryValid = validasiInput(detailTipe)
        )
    }

    suspend fun saveTipe() {
        if (validasiInput()) {
            repositoriMobil.insertTipe(
                uiStateTipe.detailTipe.toTipe()
            )
        }
    }
}
