package com.example.cotquiibocks

import android.graphics.Color
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.widget.*
import android.media.MediaPlayer
import android.content.Intent

class Recomendaciones : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_recomendaciones)

        val spGanas = findViewById<Spinner>(R.id.spGanas)
        val spDragones = findViewById<Spinner>(R.id.spDragones)
        val spSuspenso = findViewById<Spinner>(R.id.spSuspenso)

        val btnRecomendar = findViewById<Button>(R.id.btnRecomendar)
        val btnReporte = findViewById<Button>(R.id.btnReporte)
        val btnRegresar = findViewById<Button>(R.id.btnRegresar)

        val tvResultado = findViewById<TextView>(R.id.tvResultado)
        val tvProgreso = findViewById<TextView>(R.id.tvProgreso)

        val imgLibro = findViewById<ImageView>(R.id.imgLibro)

        val progresoLectura =
            findViewById<ProgressBar>(R.id.progresoLectura)

        // esta variable la declaramos para los sonidos
        var reproductor: MediaPlayer

        // Estos son los arreglos predeterminados
        // para llenar los combo spinner

        val opcionesNumeros = arrayOf(
            "1","2","3","4","5","6","7","8","9","10"
        )

        // Adaptadores: Asignar el arreglo al combo spinner
        // el adaptador va a ser el intermediario entre el objeto y los datos

        val adaptadorGanas = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            opcionesNumeros
        )

        adaptadorGanas.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )

        spGanas.adapter = adaptadorGanas

        val adaptadorDragones = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            opcionesNumeros
        )

        adaptadorDragones.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )

        spDragones.adapter = adaptadorDragones

        val adaptadorSuspenso = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            opcionesNumeros
        )

        adaptadorSuspenso.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )

        spSuspenso.adapter = adaptadorSuspenso

        // Crea el evento click

        var ganas = 0
        var dragones = 0
        var suspenso = 0
        var nivel = ""
        var porcentaje = 0

        var tipoLector = ""
        var genero = ""
        var estilo = ""
        var imagen = R.drawable.recofav

        btnRecomendar.setOnClickListener {

            ganas = spGanas.selectedItem.toString().toInt()
            dragones = spDragones.selectedItem.toString().toInt()
            suspenso = spSuspenso.selectedItem.toString().toInt()

            if (ganas >= 8 && dragones >= 7 && suspenso >= 7) {

                tvResultado.text =
                    "Te recomiendo un libro de terror oscuro, intenso y lleno de emoción."

                tvProgreso.text = "Emoción por la lectura: 100%"
                imgLibro.setImageResource(R.drawable.imterror)
                tvResultado.setTextColor(Color.RED)
                progresoLectura.progress = 100

                nivel = "emoción intensa"
                porcentaje = 100
                tipoLector = "Fan de los libros de terror"
                genero = "Terror"
                estilo = "Historias oscuras, intensas, con miedo y suspenso"
                imagen = R.drawable.imterror

                reproductor = MediaPlayer.create(this, R.raw.s4)
                reproductor.start()
            }

            else if (ganas >= 6 && dragones >= 7) {

                tvResultado.text =
                    "Te recomiendo un libro de fantasía, con dragones, magia y mundos increíbles."

                tvProgreso.text = "Emoción por la lectura: 90%"
                imgLibro.setImageResource(R.drawable.imfantasia)
                tvResultado.setTextColor(Color.rgb(128, 0, 128))
                progresoLectura.progress = 90

                nivel = "emoción fantástica"
                porcentaje = 90
                tipoLector = "Fan de los libros de fantasía"
                genero = "Fantasía"
                estilo = "Historias con magia, dragones, aventuras y mundos imaginarios"
                imagen = R.drawable.imfantasia

                reproductor = MediaPlayer.create(this, R.raw.s3)
                reproductor.start()
            }

            else if (ganas >= 6 && suspenso >= 7) {

                tvResultado.text =
                    "Te recomiendo un libro de misterio, con secretos, pistas y mucho suspenso."

                tvProgreso.text = "Emoción por la lectura: 85%"
                imgLibro.setImageResource(R.drawable.immisterio)
                tvResultado.setTextColor(Color.BLUE)
                progresoLectura.progress = 85

                nivel = "emoción misteriosa"
                porcentaje = 85
                tipoLector = "Fan de los libros de misterio"
                genero = "Misterio"
                estilo = "Historias con secretos, pistas, dudas y finales inesperados"
                imagen = R.drawable.immisterio

                reproductor = MediaPlayer.create(this, R.raw.s2)
                reproductor.start()
            }

            else if (ganas >= 7 && dragones in 4..6 && suspenso in 4..6) {

                tvResultado.text =
                    "Te recomiendo un libro de ciencia, con ideas futuristas y una historia diferente."

                tvProgreso.text = "Emoción por la lectura: 75%"
                imgLibro.setImageResource(R.drawable.imciencia)
                tvResultado.setTextColor(Color.rgb(0, 150, 136))
                progresoLectura.progress = 75

                nivel = "emoción científica"
                porcentaje = 75
                tipoLector = "Fan de los libros de ciencia"
                genero = "Ciencia"
                estilo = "Historias con ideas futuristas, curiosas e inteligentes"
                imagen = R.drawable.imciencia

                reproductor = MediaPlayer.create(this, R.raw.s5)
                reproductor.start()
            }

            else if (ganas >= 5 && dragones <= 4 && suspenso <= 4) {

                tvResultado.text =
                    "Te recomiendo un libro romántico, bonito y fácil de disfrutar."

                tvProgreso.text = "Emoción por la lectura: 60%"
                imgLibro.setImageResource(R.drawable.imromantico)
                tvResultado.setTextColor(Color.rgb(231, 84, 128))
                progresoLectura.progress = 60

                nivel = "emoción romántica"
                porcentaje = 60
                tipoLector = "Fan de los libros románticos"
                genero = "Romance"
                estilo = "Historias bonitas, emocionales, tiernas y fáciles de disfrutar"
                imagen = R.drawable.imromantico

                reproductor = MediaPlayer.create(this, R.raw.s1)
                reproductor.start()
            }

            else if (ganas <= 4) {

                tvResultado.text =
                    "Te recomiendo una lectura juvenil, cortita y ligera para empezar sin presión."

                tvProgreso.text = "Emoción por la lectura: 40%"
                imgLibro.setImageResource(R.drawable.imjuvenil)
                tvResultado.setTextColor(Color.BLUE)
                progresoLectura.progress = 40

                nivel = "emoción tranquila"
                porcentaje = 40
                tipoLector = "Fan de los libros juveniles"
                genero = "Juvenil"
                estilo = "Historias ligeras, cortas, entretenidas y fáciles de seguir"
                imagen = R.drawable.imjuvenil

                reproductor = MediaPlayer.create(this, R.raw.s5)
                reproductor.start()
            }

            else {

                tvResultado.text =
                    "Tu recomendación es una lectura sorpresa. Puedes probar algo nuevo según tu mood de hoy."

                tvProgreso.text = "Emoción por la lectura: 55%"
                imgLibro.setImageResource(R.drawable.im0re)
                tvResultado.setTextColor(Color.rgb(231, 84, 128))
                progresoLectura.progress = 55

                nivel = "emoción variada"
                porcentaje = 55
                tipoLector = "Fan de las lecturas sorpresa"
                genero = "Sorpresa"
                estilo = "Historias variadas para descubrir algo nuevo según tu mood"
                imagen = R.drawable.im0re

                reproductor = MediaPlayer.create(this, R.raw.s1)
                reproductor.start()
            }
        }

        btnReporte.setOnClickListener {



                val intent = Intent(this, Resultados::class.java)

                intent.putExtra("ganas", ganas)
                intent.putExtra("dragones", dragones)
                intent.putExtra("suspenso", suspenso)

                intent.putExtra("nivel", nivel)
                intent.putExtra("porcentaje", porcentaje)

                intent.putExtra("tipoLector", tipoLector)
                intent.putExtra("genero", genero)
                intent.putExtra("estilo", estilo)

                intent.putExtra("imagen", imagen)

                startActivity(intent)

            }


        btnRegresar.setOnClickListener {
            finish()
        }
    }
}