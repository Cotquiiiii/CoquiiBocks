package com.example.cotquiibocks

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SplashRecomendaciones : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_splash_recomendaciones)

        Handler(Looper.getMainLooper()).postDelayed({

            val intent = Intent(this, Recomendaciones::class.java)
            startActivity(intent)
            finish()

        }, 3000)
    }
}