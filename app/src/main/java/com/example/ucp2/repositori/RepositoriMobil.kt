package com.example.ucp2.repositori

import com.example.ucp2.room.Mobil
import com.example.ucp2.room.Tipe
import com.example.ucp2.room.MobilDao
import com.example.ucp2.room.TipeDao
import kotlinx.coroutines.flow.Flow

interface RepositoriMobil{
    fun getAllTipeStream(): Flow<List<Tipe>>
    suspend fun insertTipe(tipe: Tipe)
    fun getTipeStream(id: Int): Flow<Tipe?>
    suspend fun deleteTipe(tipe: Tipe)

    suspend fun updateTipe(tipe: Tipe)

    fun getAllMobilFromTipe(idTipe: Int): Flow<List<Mobil>>

    suspend fun insertMobil(mobil: Mobil)

    fun getMobilStream(id: Int): Flow<Mobil?>
    fun getAllMobilStream(): Flow<List<Mobil>>

    suspend fun deleteMobil(mobil: Mobil)
    suspend fun updateMobil(mobil: Mobil)
    fun searchMobil(query: String): Flow<List<Mobil>>
}
class OfflineRepositoriMobil(
    private val tipeDao: TipeDao,
    private val mobilDao: MobilDao
): RepositoriMobil{
    override fun getAllMobilFromTipe(idTipe: Int): Flow<List<Mobil>> =
        mobilDao.getAllMobilFromTipe(idTipe)
    override suspend fun insertMobil(mobil: Mobil) = mobilDao.insert(mobil)
    override fun getMobilStream(id: Int): Flow<Mobil?> = mobilDao.getMobil(id)
    override suspend fun deleteMobil(mobil: Mobil) = mobilDao.delete(mobil)
    override suspend fun updateMobil(mobil: Mobil) = mobilDao.update(mobil)
    override fun getAllMobilStream(): Flow<List<Mobil>> = mobilDao.getAllMobil()

    override fun getAllTipeStream(): Flow<List<Tipe>> = tipeDao.getAllTipe()
    override suspend fun insertTipe(tipe: Tipe) = tipeDao.insert(tipe)
    override fun getTipeStream(id: Int): Flow<Tipe?> = tipeDao.getTipe(id)
    override suspend fun deleteTipe(tipe: Tipe) = tipeDao.delete(tipe)
    override suspend fun updateTipe(tipe: Tipe) = tipeDao.update(tipe)
    override fun searchMobil(query: String): Flow<List<Mobil>> = mobilDao.searchMobil(query)
}
