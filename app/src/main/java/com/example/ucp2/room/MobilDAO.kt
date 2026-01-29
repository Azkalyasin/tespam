package com.example.ucp2.room

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface MobilDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(mobil: Mobil)
    
    @Update
    suspend fun update(mobil: Mobil)
    
    @Delete
    suspend fun delete(mobil: Mobil)

    @Query("SELECT * from tblMobil WHERE idTipe = :idTipe ORDER BY namaModel ASC")
    fun getAllMobilFromTipe(idTipe: Int): Flow<List<Mobil>>
    
    @Query("SELECT * from tblMobil WHERE id = :id")
    fun getMobil(id: Int): Flow<Mobil?>
    
    @Query("SELECT * from tblMobil ORDER BY namaModel ASC")
    fun getAllMobil(): Flow<List<Mobil>>
    
    // Search comprehensive: mencari di tipe, merek, dan nama model
    @Query("""
        SELECT m.* FROM tblMobil m 
        LEFT JOIN tblTipe t ON m.idTipe = t.id 
        WHERE t.namaTipe LIKE '%' || :query || '%' 
           OR m.merek LIKE '%' || :query || '%' 
           OR m.namaModel LIKE '%' || :query || '%'
        ORDER BY m.namaModel ASC
    """)
    fun searchMobil(query: String): Flow<List<Mobil>>
}