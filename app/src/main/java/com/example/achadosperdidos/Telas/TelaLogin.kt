package com.example.achadosperdidos

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.achadosperdidos.repository.Repositorio

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaLogin(navController: NavController) {

    var nome by remember { mutableStateOf("") }
    var curso by remember { mutableStateOf("") }
    var expandido by remember { mutableStateOf(false) }

    val focusManager = LocalFocusManager.current

    val listaCursos = listOf(
        "Analise e Desenvolvimento de Sistema",
        "Engenharia Civil",
        "Instrumento Musical",
        "Contrução de Edificios",
        "Informatica",
        "Edificações"
    )

    val verdePrincipal = Color(0xFF2E7D32)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF9F9F9))
            .padding(24.dp)
            .pointerInput(Unit) {
                detectTapGestures(onTap = { focusManager.clearFocus() })
            },
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Campus-Monteiro",
            style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.Bold),
            color = verdePrincipal,
            textAlign = TextAlign.Center
        )
        Text(
            text = "Achados e Perdidos",
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Gray,
            modifier = Modifier.padding(top = 4.dp)
        )

        Spacer(modifier = Modifier.height(40.dp))

        OutlinedTextField(
            value = nome,
            onValueChange = { nome = it },
            label = { Text("Seu Nome") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        ExposedDropdownMenuBox(
            expanded = expandido,
            onExpandedChange = { expandido = !expandido }
        ) {
            OutlinedTextField(
                value = curso,
                onValueChange = {},
                readOnly = true,
                label = { Text("Selecione seu Curso") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandido) },
                modifier = Modifier.fillMaxWidth().menuAnchor(),
                shape = RoundedCornerShape(12.dp)
            )

            ExposedDropdownMenu(
                expanded = expandido,
                onDismissRequest = { expandido = false }
            ) {
                listaCursos.forEach { cursoSelecionado ->
                    DropdownMenuItem(
                        text = { Text(text = cursoSelecionado) },
                        onClick = {
                            curso = cursoSelecionado
                            expandido = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = {
                if (nome.isNotBlank() && curso.isNotBlank()) {
                    Repositorio.usuarioNome = nome
                    Repositorio.usuarioCurso = curso
                    navController.navigate("mural") {
                        popUpTo("login") { inclusive = true }
                    }
                }
            },
            modifier = Modifier.fillMaxWidth().height(50.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = verdePrincipal),
            enabled = nome.isNotBlank() && curso.isNotBlank()
        ) {
            Text("Entrar no App", fontWeight = FontWeight.SemiBold, color = Color.White)
        }
    }
}