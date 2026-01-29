package com.example.ucp2.viewmodel

import com.example.ucp2.room.Tipe
import com.example.ucp2.room.Mobil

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

// Data class untuk detail Mobil
data class DetailMobil(
    val id: Int = 0,
    val idTipe: Int = 0,
    val namaTipe: String = "",
    val namaModel: String = "",
    val merek: String = "",
    val tahun: String = "",
    val tanggal: String = ""
)

// Data class untuk UI State Mobil Detail
data class DetailMobilUiState(
    val detailMobil: DetailMobil = DetailMobil()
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

// Extension function untuk konversi Mobil ke DetailMobil
fun Mobil.toDetailMobil(namaTipe: String = ""): DetailMobil = DetailMobil(
    id = id,
    idTipe = idTipe,
    namaTipe = namaTipe,
    namaModel = namaModel,
    merek = merek,
    tahun = tahun,
    tanggal = tanggal
)

// Extension function untuk konversi DetailMobil ke Mobil
fun DetailMobil.toMobil(): Mobil = Mobil(
    id = id,
    idTipe = idTipe,
    namaModel = namaModel,
    merek = merek,
    tahun = tahun,
    tanggal = tanggal
)
