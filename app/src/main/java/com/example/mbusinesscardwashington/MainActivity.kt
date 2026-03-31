package com.example.mbusinesscardwashington // Verifica que este nombre sea igual al de tu carpeta java

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Share
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
// ESTA LÍNEA ES LA MÁS IMPORTANTE PARA QUITAR EL ERROR ROJO:
import com.example.mbusinesscardwashington.R

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Surface(modifier = Modifier.fillMaxSize()) {
                BusinessCardScreen()
            }
        }
    }
}

@Composable
fun BusinessCardScreen() {
    val backgroundColor = Color(0xFFD2E8D4) // Verde clarito
    val accentColor = Color(0xFF073042)      // Verde oscuro

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Parte Superior: Logo y Nombre
        Column(
            modifier = Modifier.weight(1f).fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.mi_logo_curso),
                contentDescription = null,
                modifier = Modifier.size(120.dp).padding(bottom = 16.dp)
            )
            Text(text = "Washington Berrio", fontSize = 32.sp, color = Color.Black)
            Text(
                text = "Android Developer Student",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = accentColor
            )
        }

        // Parte Inferior: Contactos
        Column(
            modifier = Modifier.fillMaxWidth().padding(bottom = 50.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            ContactRow(Icons.Default.Phone, "+51 900 000 000", accentColor)
            ContactRow(Icons.Default.Share, "@WashingtonBerrio", accentColor)
            ContactRow(Icons.Default.Email, "washington@tecsup.edu.pe", accentColor)
        }
    }
}

@Composable
fun ContactRow(icon: ImageVector, text: String, color: Color) {
    Row(modifier = Modifier.fillMaxWidth(0.7f), verticalAlignment = Alignment.CenterVertically) {
        Icon(imageVector = icon, contentDescription = null, tint = color, modifier = Modifier.size(24.dp))
        Text(text = text, modifier = Modifier.padding(start = 20.dp), color = Color.Black)
    }
}