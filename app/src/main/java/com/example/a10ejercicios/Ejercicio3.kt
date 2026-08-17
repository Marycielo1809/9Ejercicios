package com.example.a10ejercicios

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast

class Ejercicio3 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ejercicio3)

        val progressBar = findViewById<ProgressBar>(R.id.progressBar)
        val txtPorcentaje = findViewById<TextView>(R.id.txtPorcentaje)
        val btnIniciar = findViewById<Button>(R.id.btnIniciar)

        val handler = Handler(Looper.getMainLooper())

        btnIniciar.setOnClickListener {

            progressBar.visibility = View.VISIBLE
            progressBar.progress = 0
            txtPorcentaje.text = "0%"

            handler.postDelayed({

                progressBar.progress = 30
                txtPorcentaje.text = "30%"

            },1000)

            handler.postDelayed({

                progressBar.progress = 60
                txtPorcentaje.text = "60%"

            },2000)

            handler.postDelayed({

                progressBar.progress = 100
                txtPorcentaje.text = "100%"

            },3000)

            handler.postDelayed({

                progressBar.visibility = View.GONE
                Toast.makeText(
                    this,
                    "Proceso completado",
                    Toast.LENGTH_LONG
                ).show()

            },3500)

        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}