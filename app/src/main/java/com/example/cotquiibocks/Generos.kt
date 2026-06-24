package com.example.cotquiibocks

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.widget.*
import android.media.MediaPlayer

class Generos : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_generos)

        val spGeneros = findViewById<Spinner>(R.id.spGeneros)

        val btnEnviarGenero = findViewById<Button>(R.id.btnEnviarGenero)
        val btnRegresar = findViewById<Button>(R.id.btnRegresar)

        val tvResultadoGenero = findViewById<TextView>(R.id.tvResultadoGenero)

        val imgGeneroSeleccionado =
            findViewById<ImageView>(R.id.imgGeneroSeleccionado)

        var reproductor: MediaPlayer

        val opcionesGeneros = arrayOf(
            "Romántico",
            "Misterio",
            "Fantasía",
            "Terror",
            "Juvenil",
            "Ciencia ficción"
        )

        // -----------------------------------------------------------------------------------------------------------

        val adaptadorGeneros = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            opcionesGeneros
        )

        adaptadorGeneros.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )

        spGeneros.adapter = adaptadorGeneros

        // -----------------------------------------------------------------------------------------------------------------

        btnEnviarGenero.setOnClickListener {

            val genero = spGeneros.selectedItem.toString()

            tvResultadoGenero.text =
                "Seleccionaste el genero: $genero"

            if (genero == "Romántico") {

                imgGeneroSeleccionado.setImageResource(R.drawable.im1)

                reproductor = MediaPlayer.create(this, R.raw.s1)
                reproductor.start()
            }

            else if (genero == "Misterio") {

                imgGeneroSeleccionado.setImageResource(R.drawable.im2)

                reproductor = MediaPlayer.create(this, R.raw.s1)
                reproductor.start()
            }

            else if (genero == "Fantasía") {

                imgGeneroSeleccionado.setImageResource(R.drawable.im3)

                reproductor = MediaPlayer.create(this, R.raw.s1)
                reproductor.start()
            }

            else if (genero == "Terror") {

                imgGeneroSeleccionado.setImageResource(R.drawable.im4)

                reproductor = MediaPlayer.create(this, R.raw.s1)
                reproductor.start()
            }

            else if (genero == "Juvenil") {

                imgGeneroSeleccionado.setImageResource(R.drawable.im5)

                reproductor = MediaPlayer.create(this, R.raw.s1)
                reproductor.start()
            }

            else if (genero == "Ciencia ficción") {

                imgGeneroSeleccionado.setImageResource(R.drawable.im6)

                reproductor = MediaPlayer.create(this, R.raw.s1)
                reproductor.start()
            }
        }

        // ahhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhhaaaaaaaaaaaaaaaaaaahhhhhhhhhhhhhhhhh

        btnRegresar.setOnClickListener {
            finish()
        }
    }
}