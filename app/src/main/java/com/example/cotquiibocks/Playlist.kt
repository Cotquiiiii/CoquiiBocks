package com.example.cotquiibocks

import android.media.MediaPlayer
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.widget.*

class Playlist : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_playlist)

        val btnReproducir1 = findViewById<Button>(R.id.btnReproducir1)
        val btnReproducir2 = findViewById<Button>(R.id.btnReproducir2)
        val btnReproducir3 = findViewById<Button>(R.id.btnReproducir3)
        val btnRegresar = findViewById<Button>(R.id.btnRegresar)

        btnReproducir1.setOnClickListener {
            val sonido = MediaPlayer.create(this, R.raw.m1m)
            sonido.start()
        }

        btnReproducir2.setOnClickListener {
            val sonido = MediaPlayer.create(this, R.raw.m2m)
            sonido.start()
        }

        btnReproducir3.setOnClickListener {
            val sonido = MediaPlayer.create(this, R.raw.m3m)
            sonido.start()
        }

        btnRegresar.setOnClickListener {
            finish()
        }
    }
}