package com.example.achadosperdidos

import android.graphics.Bitmap
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.achadosperdidos.repository.Repositorio

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaCadastroFoto(navController: NavController) {
    var nomeObjeto by remember { mutableStateOf("") }
    var fotoBitmap by remember { mutableStateOf<Bitmap?>(null) }

    val focusManager = LocalFocusManager.current
    val verdePrincipal = Color(0xFF2E7D32)

    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicturePreview()
    ) { bitmap -> if (bitmap != null) fotoBitmap = bitmap }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Novo Item", fontWeight = FontWeight.Bold, color = Color.White) },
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
                text = "Passo 1: Identificar o Objeto",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = verdePrincipal
            )
            Spacer(modifier = Modifier.height(24.dp))

            OutlinedTextField(
                value = nomeObjeto, onValueChange = { nomeObjeto = it },
                label = { Text("O que você encontrou?") },
                placeholder = { Text("Ex: Chaveiro, Garrafa...") },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            )
            Spacer(modifier = Modifier.height(20.dp))

            OutlinedButton(
                onClick = { cameraLauncher.launch(null) },
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = verdePrincipal)
            ) {
                Text("Tirar Foto do Objeto")
            }
            Spacer(modifier = Modifier.height(24.dp))

            fotoBitmap?.let { bitmap ->
                Card(
                    modifier = Modifier.size(160.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Image(bitmap = bitmap.asImageBitmap(), contentDescription = null, contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
                }
            }
            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    if (nomeObjeto.isNotBlank()) {
                        Repositorio.nomeTemporario = nomeObjeto
                        Repositorio.fotoTemporaria = fotoBitmap
                        navController.navigate("confirmacao")
                    }
                },
                modifier = Modifier.fillMaxWidth().height(48.dp),
                enabled = nomeObjeto.isNotBlank(),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = verdePrincipal)
            ) { Text("Avançar", fontWeight = FontWeight.Bold, color = Color.White) }
        }
    }
}