package com.example.achadosperdidos.repository

import android.graphics.Bitmap
import androidx.compose.runtime.mutableStateListOf
import com.example.achadosperdidos.model.ItemPerdido

object Repositorio {
    // Dados do usuário logado
    var usuarioNome: String = ""
    var usuarioCurso: String = ""

    // Lista visível por todas as telas do app
    val listaItens = mutableStateListOf<ItemPerdido>(
        ItemPerdido(1, "Chaveiro de Carro", "Estacionamento Bloco C"),
        ItemPerdido(2, "Caderno de Anotações", "Biblioteca - Mesa 12")
    )

    // Variáveis temporárias para o cadastro
    var nomeTemporario: String = ""
    var fotoTemporaria: Bitmap? = null
}