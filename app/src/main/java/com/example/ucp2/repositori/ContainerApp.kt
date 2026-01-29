package com.example.ucp2.repositori


import android.app.Application
import android.content.Context
import com.example.ucp2.room.DatabaseMobil

interface ContainerApp {
    val repositoryMobil: RepositoriMobil

}

class ContainerDataApp(private val context: Context):
    ContainerApp{
    override val repositoryMobil: RepositoriMobil by lazy {
        val database = DatabaseMobil.getDatabase(context)

        OfflineRepositoriMobil(
            mobilDao = database.mobilDao(),
            tipeDao = database.tipeDao()

        )
    }

}

class AplikasiMobil : Application() {
    lateinit var container: ContainerApp

    override fun onCreate() {
        super.onCreate()
        container = ContainerDataApp(context=this)
    }
}