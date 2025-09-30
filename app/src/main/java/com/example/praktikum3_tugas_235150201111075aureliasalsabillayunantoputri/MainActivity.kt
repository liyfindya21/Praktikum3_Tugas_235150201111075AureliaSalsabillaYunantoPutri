package com.example.praktikum3_tugas_235150201111075aureliasalsabillayunantoputri

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.praktikum3_tugas_235150201111075aureliasalsabillayunantoputri.ui.theme.Praktikum3_Tugas_235150201111075AureliaSalsabillaYunantoPutriTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Praktikum3_Tugas_235150201111075AureliaSalsabillaYunantoPutriTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    TugasPraktikumScreen()
                }
            }
        }
    }
}

@Composable
fun TugasPraktikumScreen() {
    // Menggunakan LazyColumn agar bisa di-scroll jika kontennya panjang
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(24.dp) // Jarak antar komponen
    ) {
        item {
            CounterApp()
        }
        item {
            Divider()
        }
        item {
            ColorToggleBox()
        }
        item {
            Divider()
        }
        item {
            InteractiveProfileApp()
        }
    }
}

// =================================================================
// TUGAS 1: APLIKASI COUNTER PLUS-MINUS
// =================================================================
@Composable
fun CounterApp() {
    var count by remember { mutableStateOf(0) }

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = "1. Aplikasi Counter Plus-Minus", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "Nilai Counter: $count", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Button(onClick = { count++ }) {
                Text("Tambah (+)")
            }
            // Tombol kurang hanya berfungsi jika count > 0
            Button(
                onClick = { if (count > 0) count-- },
                enabled = count > 0 // Tombol nonaktif jika count = 0
            ) {
                Text("Kurang (-)")
            }
        }
    }
}

// =================================================================
// TUGAS 2: TOMBOL TOGGLE WARNA
// =================================================================
@Composable
fun ColorToggleBox() {
    // State untuk menentukan warna. true = Merah, false = Hijau
    var isRed by remember { mutableStateOf(true) }
    val currentColor = if (isRed) Color.Red else Color.Green

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = "2. Tombol Toggle Warna", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(16.dp))
        Box(
            modifier = Modifier
                .size(200.dp)
                .background(currentColor)
                .clickable { isRed = !isRed } // State dibalik setiap kali diklik
        ) {
            Text(
                text = "Klik untuk ganti warna",
                color = Color.White,
                modifier = Modifier.align(Alignment.Center)
            )
        }
    }
}

// =================================================================
// TUGAS 3: APLIKASI PROFIL INTERAKTIF
// =================================================================
@Composable
fun InteractiveProfileApp() {
    var isFollowed by remember { mutableStateOf(false) }

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = "3. Aplikasi Profil Interaktif", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(16.dp))

        Image(
            painter = painterResource(id = R.drawable.avatar),
            contentDescription = "Foto Profil",
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = "Aurelia Salsabilla", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Text(text = "Mahasiswa Teknik Informatika", color = Color.Gray)
        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = { isFollowed = !isFollowed }) {
            Text(if (isFollowed) "Unfollow" else "Follow")
        }
        Spacer(modifier = Modifier.height(8.dp))

        // Indikator teks di bawah tombol
        Text(
            text = if (isFollowed) "Anda mengikuti akun ini." else "Anda belum mengikuti akun ini.",
            color = if (isFollowed) Color(0xFF006400) else Color.Gray, // Warna hijau tua jika follow
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    Praktikum3_Tugas_235150201111075AureliaSalsabillaYunantoPutriTheme {
        TugasPraktikumScreen()
    }
}