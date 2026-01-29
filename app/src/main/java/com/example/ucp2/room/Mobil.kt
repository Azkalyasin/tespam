package com.example.ucp2.room
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "tblMobil",
    foreignKeys = [
        ForeignKey(
            entity = Tipe::class,
            parentColumns = ["id"],
            childColumns = ["idTipe"],
            onDelete = ForeignKey.Companion.CASCADE
        )
    ]
)
data class Mobil(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val idTipe: Int,
    val namaModel: String,
    val merek: String,
    val tahun: String,
    val tanggal: String
)