package com.example.ucp2.viewmodel

import com.example.ucp2.room.Tipe

// Data class untuk detail Tipe
data class DetailTipe(
    val id: Int = 0,
    val namaTipe: String = ""
)

// Data class untuk UI State Tipe
data class UIStateTipe(
    val detailTipe: DetailTipe = DetailTipe(),
    val isEntryValid: Boolean = false
)

// Extension functions untuk konversi Tipe <-> DetailTipe
fun Tipe.toDetailTipe(): DetailTipe = DetailTipe(
    id = id,
    namaTipe = namaTipe
)

fun DetailTipe.toTipe(): Tipe = Tipe(
    id = id,
    namaTipe = namaTipe
)

// Extension function untuk konversi Tipe ke UIStateTipe
fun Tipe.toUiStateTipe(isEntryValid: Boolean = false): UIStateTipe = UIStateTipe(
    detailTipe = this.toDetailTipe(),
    isEntryValid = isEntryValid
)
