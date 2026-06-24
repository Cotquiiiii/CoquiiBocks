package com.example.cotquiibocks

import android.media.MediaPlayer
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.widget.*

class Favoritos : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_favoritos)

        val spFavoritos = findViewById<Spinner>(R.id.spFavoritos)
        val btnBuscarFavorito = findViewById<Button>(R.id.btnBuscarFavorito)
        val btnRegresar = findViewById<Button>(R.id.btnRegresar)

        val tvResultadoFavorito = findViewById<TextView>(R.id.tvResultadoFavorito)
        val tvResumenFavorito = findViewById<TextView>(R.id.tvResumenFavorito)
        val tvProgresoFavorito = findViewById<TextView>(R.id.tvProgresoFavorito)

        val imgLibroFavorito = findViewById<ImageView>(R.id.imgLibroFavorito)
        val progressFavorito = findViewById<ProgressBar>(R.id.progressFavorito)

        val generos = arrayOf(
            "Seleccione",
            "Romance",
            "Misterio",
            "Fantasía",
            "Terror",
            "Juvenil"
        )

        val adaptador = ArrayAdapter(this, android.R.layout.simple_spinner_item, generos)
        adaptador.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spFavoritos.adapter = adaptador

        btnBuscarFavorito.setOnClickListener {

            val genero = spFavoritos.selectedItem.toString()

            if (genero == "Romance") {

                tvResultadoFavorito.text = "Favorito de Romance: Orgullo y Prejuicio"
                tvResumenFavorito.text = "Una historia de amor entre Elizabeth Bennet y el señor Darcy, donde el orgullo, los prejuicios y los sentimientos cambian la forma en que ambos se ven."

                imgLibroFavorito.setImageResource(R.drawable.fav1)

                progressFavorito.progress = 90
                tvProgresoFavorito.text = "Progreso de lectura: 90%"

                val sonido = MediaPlayer.create(this, R.raw.s3)
                sonido.start()

            } else if (genero == "Misterio") {

                tvResultadoFavorito.text = "Favorito de Misterio: Sherlock Holmes"
                tvResumenFavorito.text = "Sherlock Holmes resuelve casos llenos de pistas, secretos y sospechosos, usando su inteligencia y observación para descubrir la verdad."

                imgLibroFavorito.setImageResource(R.drawable.favm)

                progressFavorito.progress = 80
                tvProgresoFavorito.text = "Progreso de lectura: 80%"

                val sonido = MediaPlayer.create(this, R.raw.s3)
                sonido.start()

            } else if (genero == "Fantasía") {

                tvResultadoFavorito.text = "Favorito de Fantasía: Alas de Hierro"
                tvResumenFavorito.text = "Una historia de dragones, magia y valentía, donde la protagonista debe enfrentar peligros y demostrar que puede ser más fuerte de lo que todos creen."

                imgLibroFavorito.setImageResource(R.drawable.fav3)

                progressFavorito.progress = 100
                tvProgresoFavorito.text = "Progreso de lectura: 100%"

                val sonido = MediaPlayer.create(this, R.raw.s3)
                sonido.start()

            } else if (genero == "Terror") {

                tvResultadoFavorito.text = "Favorito de Terror: It"
                tvResumenFavorito.text = "Un grupo de amigos enfrenta a una presencia aterradora que aparece en su pueblo y que se alimenta del miedo de las personas."

                imgLibroFavorito.setImageResource(R.drawable.fav2)

                progressFavorito.progress = 70
                tvProgresoFavorito.text = "Progreso de lectura: 70%"

                val sonido = MediaPlayer.create(this, R.raw.s3)
                sonido.start()

            } else if (genero == "Juvenil") {

                tvResultadoFavorito.text = "Favorito Juvenil: Bajo la misma estrella"
                tvResumenFavorito.text = "Dos jóvenes se conocen mientras enfrentan momentos difíciles, creando una historia emotiva sobre amor, esperanza y el valor de vivir."

                imgLibroFavorito.setImageResource(R.drawable.fav)

                progressFavorito.progress = 85
                tvProgresoFavorito.text = "Progreso de lectura: 85%"

                val sonido = MediaPlayer.create(this, R.raw.s3)
                sonido.start()

            } else {

                tvResultadoFavorito.text = "Selecciona un género para buscar tu favorito"
                tvResumenFavorito.text = ""

                imgLibroFavorito.setImageResource(R.drawable.favt)

                progressFavorito.progress = 0
                tvProgresoFavorito.text = "Progreso de lectura: 0%"
            }
        }

        btnRegresar.setOnClickListener {
            finish()
        }
    }
}