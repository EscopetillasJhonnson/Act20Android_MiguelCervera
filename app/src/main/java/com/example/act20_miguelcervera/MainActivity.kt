package com.example.act20_miguelcervera

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlinx.coroutines.*
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private lateinit var btnDownload: Button
    private lateinit var txtStatus: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnDownload = findViewById(R.id.btnDownload)
        txtStatus = findViewById(R.id.txtStatus)

        btnDownload.setOnClickListener {
            iniciarDescarga()
        }
    }

    private fun iniciarDescarga() {
        CoroutineScope(Dispatchers.Main).launch {
            txtStatus.text = "Descargando..."

            withContext(Dispatchers.IO) {
                val delayAleatorio = Random.nextLong(2000, 5000)
                delay(delayAleatorio)
            }

            txtStatus.text = "¡Descargado correctamente!"
        }
    }
}