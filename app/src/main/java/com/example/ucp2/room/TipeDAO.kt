package com.example.ucp2.room

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface TipeDao {
    @Query("SELECT * from tblTipe ORDER BY namaTipe ASC")
    fun getAllTipe(): Flow<List<Tipe>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(tipe: Tipe)

    @Query("SELECT * from tblTipe WHERE id = :id")
    fun getTipe(id: Int): Flow<Tipe?>

    @Update
    suspend fun update (tipe: Tipe)
    @Delete
    suspend fun delete (tipe: Tipe)

}