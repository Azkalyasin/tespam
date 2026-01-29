package com.example.ucp2.room
import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Mobil::class, Tipe::class], version = 1, exportSchema = false)
abstract class DatabaseMobil : RoomDatabase(){
    abstract fun mobilDao(): MobilDao
    abstract fun tipeDao(): TipeDao

    companion object{
        @Volatile
        private var Instance: DatabaseMobil? = null
        fun getDatabase(context: Context): DatabaseMobil{
            return Instance ?: synchronized(this){
                Room.databaseBuilder(
                    context,
                    DatabaseMobil::class.java,
                    "mobil_database"
                ).build().also {
                    Instance = it
                }
            }
        }
    }
}