package com.example.achadosperdidos.model

import android.graphics.Bitmap

data class ItemPerdido(
    val id: Int,
    val nome: String,
    val localOndeFoiEncontrado: String = "",
    val foto: Bitmap? = null
)