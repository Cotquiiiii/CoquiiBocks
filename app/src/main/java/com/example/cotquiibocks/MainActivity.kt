package com.example.cotquiibocks

import android.content.Intent
import androidx.activity.ComponentActivity
import android.os.Bundle
import android.widget.Button

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnGeneros = findViewById<Button>(R.id.btnGeneros)
        val btnAcercaDe = findViewById<Button>(R.id.btnAcercaDe)
        val btnRecomendacion = findViewById<Button>(R.id.btnRecomendacion)
        val btnFavoritos = findViewById<Button>(R.id.btnFavoritos)
        val btnPlaylist = findViewById<Button>(R.id.btnPlaylist)

        btnGeneros.setOnClickListener {

            val intent = Intent(this, SplashGeneroActivity::class.java)
            startActivity(intent)

        }
        btnAcercaDe.setOnClickListener {

            val intent = Intent(this, AcercaDe::class.java)
            startActivity(intent)

        }

        btnRecomendacion.setOnClickListener {

            val intent = Intent(this, SplashRecomendaciones::class.java)
            startActivity(intent)

        }

        btnFavoritos.setOnClickListener {

            val intent = Intent(this, SplashFav::class.java)
            startActivity(intent)

        }

        btnPlaylist.setOnClickListener {

            val intent = Intent(this, SplashPlay::class.java)
            startActivity(intent)

        }
    }
}