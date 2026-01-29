package com.example.ucp2.room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tblTipe")
data class Tipe(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val namaTipe: String
)