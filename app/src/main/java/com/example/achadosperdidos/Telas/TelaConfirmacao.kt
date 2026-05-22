package com.example.achadosperdidos

import androidx.compose.foundation.Image
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.achadosperdidos.model.ItemPerdido
import com.example.achadosperdidos.repository.Repositorio

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaConfirmacao(navController: NavController) {
    var localRetirada by remember { mutableStateOf("") }
    var blocoSelecionado by remember { mutableStateOf("") }
    var expandido by remember { mutableStateOf(false) }

    val listaBlocos = listOf(
        "Bloco A",
        "Bloco B",
        "Bloco C",
        "Bloco D",
        "Bloco E",
        "Bloco Administrativo",
        "Auditório",
        "Biblioteca",
        "Quadra",
        "Restaurante"
    )

    val focusManager = LocalFocusManager.current
    val verdePrincipal = Color(0xFF2E7D32)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Confirmar Local", fontWeight = FontWeight.Bold, color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = verdePrincipal)
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(24.dp)
                .pointerInput(Unit) {
                    detectTapGestures(onTap = { focusManager.clearFocus() })
                },
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Passo 2: Onde está o objeto?",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = verdePrincipal
            )
            Spacer(modifier = Modifier.height(20.dp))

            Repositorio.fotoTemporaria?.let { bitmap ->
                Card(
                    modifier = Modifier.size(160.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Image(bitmap = bitmap.asImageBitmap(), contentDescription = null, contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
                }
                Spacer(modifier = Modifier.height(16.dp))
            }

            Text(text = "Item: ${Repositorio.nomeTemporario}", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold))
            Spacer(modifier = Modifier.height(20.dp))

            ExposedDropdownMenuBox(
                expanded = expandido,
                onExpandedChange = { expandido = !expandido }
            ) {
                OutlinedTextField(
                    value = blocoSelecionado,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Selecione o Bloco ") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandido) },
                    modifier = Modifier.fillMaxWidth().menuAnchor(),
                    shape = RoundedCornerShape(12.dp)
                )

                ExposedDropdownMenu(
                    expanded = expandido,
                    onDismissRequest = { expandido = false }
                ) {
                    listaBlocos.forEach { bloco ->
                        DropdownMenuItem(
                            text = { Text(text = bloco) },
                            onClick = {
                                blocoSelecionado = bloco
                                expandido = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = localRetirada, onValueChange = { localRetirada = it },
                label = { Text("Detalhes do local onde foi deixado") },
                placeholder = { Text("Ex: Na mesa do professor, armário 12...") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )
            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    if (localRetirada.isNotBlank()) {
                        val localFinal = if (blocoSelecionado.isNotBlank()) {
                            "$blocoSelecionado - $localRetirada"
                        } else {
                            localRetirada
                        }

                        val novoItem = ItemPerdido(
                            id = Repositorio.listaItens.size + 1,
                            nome = Repositorio.nomeTemporario,
                            localOndeFoiEncontrado = localFinal,
                            foto = Repositorio.fotoTemporaria
                        )
                        Repositorio.listaItens.add(0, novoItem)
                        Repositorio.nomeTemporario = ""
                        Repositorio.fotoTemporaria = null
                        navController.popBackStack("mural", inclusive = false)
                    }
                },
                modifier = Modifier.fillMaxWidth().height(48.dp),
                enabled = localRetirada.isNotBlank(),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = verdePrincipal)
            ) { Text("Publicar no Mural", fontWeight = FontWeight.Bold, color = Color.White) }
        }
    }
}