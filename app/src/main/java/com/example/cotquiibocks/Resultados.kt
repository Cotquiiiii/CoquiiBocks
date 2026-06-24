package com.example.cotquiibocks

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.*
import android.content.Intent

class Resultados : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_resultados)
        val imgReporte = findViewById<ImageView>(R.id.imgReporte)

        val tvPorcentaje = findViewById<TextView>(R.id.tvPorcentaje)
        val progresoReporte = findViewById<ProgressBar>(R.id.progresoReporte)

        val tvTipoLector = findViewById<TextView>(R.id.tvTipoLector)
        val tvGenero = findViewById<TextView>(R.id.tvGenero)
        val tvEstilo = findViewById<TextView>(R.id.tvEstilo)
        val tvNivel = findViewById<TextView>(R.id.tvNivel)

        val tvFrase = findViewById<TextView>(R.id.tvFrase)
        val tvRecomendacion = findViewById<TextView>(R.id.tvRecomendacion)

        val btnVolver = findViewById<Button>(R.id.btnVolver)

        // Recuperamos los datos desde Recomendaciones

        val ganas = intent.getIntExtra("ganas", 0)
        val dragones = intent.getIntExtra("dragones", 0)
        val suspenso = intent.getIntExtra("suspenso", 0)

        val nivel = intent.getStringExtra("nivel")
        val porcentaje = intent.getIntExtra("porcentaje", 0)

        val tipoLector = intent.getStringExtra("tipoLector")
        val genero = intent.getStringExtra("genero")
        val estilo = intent.getStringExtra("estilo")

        val imagen = intent.getIntExtra("imagen", R.drawable.recofav)

        // Mostramos los datos en el reporte

        imgReporte.setImageResource(imagen)

        tvPorcentaje.text = "Emoción por la lectura: $porcentaje%"
        progresoReporte.progress = porcentaje

        tvTipoLector.text = "Tipo de lectora: $tipoLector"
        tvGenero.text = "Género recomendado: $genero"
        tvEstilo.text = "Estilo de libro: $estilo"
        tvNivel.text = "Nivel detectado: $nivel"

        if (porcentaje <= 39) {

            imgReporte.setImageResource(R.drawable.reportetranquila)

            tvFrase.text =
                "Estás empezando a conectar con la lectura poco a poco."

            tvRecomendacion.text =
                "Te conviene elegir libros cortos, ligeros y fáciles de disfrutar para no sentir presión."

        }
        else if (porcentaje <= 69) {

            imgReporte.setImageResource(R.drawable.reportecuriosa)

            tvFrase.text =
                "Tienes una buena conexión con los libros y ya sabes qué tipo de historias te llaman la atención."

            tvRecomendacion.text =
                "Sigue explorando géneros que combinen emoción, curiosidad y una historia que te atrape."

        }
        else {

            imgReporte.setImageResource(R.drawable.reportefan)

            tvFrase.text =
                "Definitivamente eres fan de las historias que te hacen imaginar, sentir y querer seguir leyendo."

            tvRecomendacion.text =
                "Tu estilo lector es fuerte, así que puedes probar libros más intensos, largos o con tramas más profundas."

        }

        btnVolver.setOnClickListener {

            val intent = Intent(this, Recomendaciones::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
            startActivity(intent)
            finish()
            }
        }
    }