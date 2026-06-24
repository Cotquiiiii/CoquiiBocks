package com.example.cotquiibocks

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContentView(R.layout.activity_splash)

        Handler(Looper.getMainLooper()).postDelayed({

            val intent = Intent(this, MainActivity::class.java)

            startActivity(intent)

            finish()

        }, 2000)
    }
}

// El Handler es una clase que nos permite ejecutar tareas,
// programarlas para más tarde o enviar mensajes.

// Looper es un hilo que está verificando si hay algo que ejecutar.

// Crea un programador de tareas.

// El postDelayed ejecuta algo después de cierto tiempo.