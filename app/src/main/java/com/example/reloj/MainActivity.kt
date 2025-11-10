package com.example.reloj

import android.media.MediaPlayer
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : ComponentActivity() {
    private var mediaPlayer: MediaPlayer? = null
    private val audioQueue = mutableListOf<Int>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            RelojApp()
        }
    }

    @Composable
    fun RelojApp() {
        var currentTime by remember { mutableStateOf(getCurrentTime()) }

        LaunchedEffect(Unit) {
            while (true) {
                currentTime = getCurrentTime()
                delay(1000)
            }
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF1A1A1A)),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                // Reloj digital
                Text(
                    text = currentTime,
                    fontSize = 72.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF00D9FF),
                    letterSpacing = 4.sp
                )

                Spacer(modifier = Modifier.height(48.dp))

                // Botón para escuchar la hora
                Button(
                    onClick = { speakTime() },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF0047AB)
                    ),
                    modifier = Modifier
                        .width(240.dp)
                        .height(56.dp)
                ) {
                    Text(
                        text = "Escuchar la hora",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }

    private fun getCurrentTime(): String {
        val sdf = SimpleDateFormat("hh:mm:ss a", Locale.getDefault())
        return sdf.format(Date())
    }

    private fun speakTime() {
        val calendar = Calendar.getInstance()
        val hour = calendar.get(Calendar.HOUR)
        val minute = calendar.get(Calendar.MINUTE)
        val amPm = calendar.get(Calendar.AM_PM)

        // Limpiar cola anterior
        audioQueue.clear()

        // Construir la secuencia de audios
        audioQueue.add(R.raw.son_las) // "Son las"

        // Agregar hora
        val hourResId = getHourResourceId(if (hour == 0) 12 else hour)
        audioQueue.add(hourResId)

        // Agregar minutos si no son en punto
        if (minute == 0) {
            audioQueue.add(R.raw.en_punto) // "en punto"
        } else {
            audioQueue.add(R.raw.con) // "con"
            audioQueue.add(getMinuteResourceId(minute))
        }

        // Agregar AM/PM
        audioQueue.add(if (amPm == Calendar.AM) R.raw.am else R.raw.pm)

        // Reproducir secuencia
        playNextAudio()
    }

    private fun playNextAudio() {
        if (audioQueue.isEmpty()) {
            mediaPlayer?.release()
            mediaPlayer = null
            return
        }

        val audioResId = audioQueue.removeAt(0)

        mediaPlayer?.release()
        mediaPlayer = MediaPlayer.create(this, audioResId)
        mediaPlayer?.setOnCompletionListener {
            playNextAudio()
        }
        mediaPlayer?.start()
    }

    private fun getHourResourceId(hour: Int): Int {
        return when (hour) {
            1 -> R.raw.una
            2 -> R.raw.dos
            3 -> R.raw.tres
            4 -> R.raw.cuatro
            5 -> R.raw.cinco
            6 -> R.raw.seis
            7 -> R.raw.siete
            8 -> R.raw.ocho
            9 -> R.raw.nueve
            10 -> R.raw.diez
            11 -> R.raw.once
            12 -> R.raw.doce
            else -> R.raw.una
        }
    }

    private fun getMinuteResourceId(minute: Int): Int {
        return when (minute) {
            1 -> R.raw.uno
            2 -> R.raw.dos
            3 -> R.raw.tres
            4 -> R.raw.cuatro
            5 -> R.raw.cinco
            6 -> R.raw.seis
            7 -> R.raw.siete
            8 -> R.raw.ocho
            9 -> R.raw.nueve
            10 -> R.raw.diez
            11 -> R.raw.once
            12 -> R.raw.doce
            13 -> R.raw.trece
            14 -> R.raw.catorce
            15 -> R.raw.quince
            16 -> R.raw.dieciseis
            17 -> R.raw.diecisiete
            18 -> R.raw.dieciocho
            19 -> R.raw.diecinueve
            20 -> R.raw.veinte
            21 -> R.raw.veintiuno
            22 -> R.raw.veintidos
            23 -> R.raw.veintitres
            24 -> R.raw.veinticuatro
            25 -> R.raw.veinticinco
            26 -> R.raw.veintiseis
            27 -> R.raw.veintisiete
            28 -> R.raw.veintiocho
            29 -> R.raw.veintinueve
            30 -> R.raw.treinta
            31 -> R.raw.treinta_y_uno
            32 -> R.raw.treinta_y_dos
            33 -> R.raw.treinta_y_tres
            34 -> R.raw.treinta_y_cuatro
            35 -> R.raw.treinta_y_cinco
            36 -> R.raw.treinta_y_seis
            37 -> R.raw.treinta_y_siete
            38 -> R.raw.treinta_y_ocho
            39 -> R.raw.treinta_y_nueve
            40 -> R.raw.cuarenta
            41 -> R.raw.cuarenta_y_uno
            42 -> R.raw.cuarenta_y_dos
            43 -> R.raw.cuarenta_y_tres
            44 -> R.raw.cuarenta_y_cuatro
            45 -> R.raw.cuarenta_y_cinco
            46 -> R.raw.cuarenta_y_seis
            47 -> R.raw.cuarenta_y_siete
            48 -> R.raw.cuarenta_y_ocho
            49 -> R.raw.cuarenta_y_nueve
            50 -> R.raw.cincuenta
            51 -> R.raw.cincuenta_y_uno
            52 -> R.raw.cincuenta_y_dos
            53 -> R.raw.cincuenta_y_tres
            54 -> R.raw.cincuenta_y_cuatro
            55 -> R.raw.cincuenta_y_cinco
            56 -> R.raw.cincuenta_y_seis
            57 -> R.raw.cincuenta_y_siete
            58 -> R.raw.cincuenta_y_ocho
            59 -> R.raw.cincuenta_y_nueve
            else -> R.raw.uno // Fallback por si acaso
        }
    }

    override fun onDestroy() {
        mediaPlayer?.release()
        mediaPlayer = null
        super.onDestroy()
    }
}