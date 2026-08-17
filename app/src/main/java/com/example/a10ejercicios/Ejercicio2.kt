package com.example.a10ejercicios

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast

class Ejercicio2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ejercicio2)
        val rgEquipos = findViewById<RadioGroup>(R.id.rgEquipos)
        val btnSeleccionar = findViewById<Button>(R.id.btnSeleccionar)

        btnSeleccionar.setOnClickListener {

            val idSeleccionado = rgEquipos.checkedRadioButtonId

            if (idSeleccionado == -1) {
                Toast.makeText(this, "Seleccione un equipo", Toast.LENGTH_SHORT).show()
            } else {

                val radioSeleccionado = findViewById<RadioButton>(idSeleccionado)

                Toast.makeText(
                    this,
                    "Equipo seleccionado: ${radioSeleccionado.text}",
                    Toast.LENGTH_LONG
                ).show()

                // Deshabilitar todas las opciones para que no pueda cambiar
                for (i in 0 until rgEquipos.childCount) {
                    rgEquipos.getChildAt(i).isEnabled = false
                }

                // También puedes deshabilitar el botón
                btnSeleccionar.isEnabled = false
        }
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
