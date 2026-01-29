package com.example.ucp2.navigation

import androidx.annotation.StringRes

interface DestinasiNavigasi {
    val route: String
    @get:StringRes
    val titleRes: Int
}
