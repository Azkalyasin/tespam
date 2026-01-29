package com.example.ucp2.viewmodel.provider
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.ucp2.repositori.AplikasiMobil
import com.example.ucp2.viewmodel.DetailViewModel
import com.example.ucp2.viewmodel.EditViewModel
import com.example.ucp2.viewmodel.EntryViewModel
import com.example.ucp2.viewmodel.HomeViewModel
import com.example.ucp2.viewmodel.MobilEntryViewModel


object PenyediaViewModel{
    val Factory = viewModelFactory{
        initializer {
            HomeViewModel(aplikasiMobil().container.repositoryMobil)
        }
        initializer {
            EntryViewModel(aplikasiMobil().container.repositoryMobil)
        }
        initializer {
            DetailViewModel(
                this.createSavedStateHandle(),
                aplikasiMobil().container.repositoryMobil
            )
        }
        initializer {
            EditViewModel(
                this.createSavedStateHandle(),
                aplikasiMobil().container.repositoryMobil
            )
        }
        initializer {
            MobilEntryViewModel(
                this.createSavedStateHandle(),
                aplikasiMobil().container.repositoryMobil
            )
        }
    }
}

fun CreationExtras.aplikasiMobil(): AplikasiMobil =
    (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as AplikasiMobil)