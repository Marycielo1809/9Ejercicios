package com.example.a10ejercicios

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import android.widget.Button
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts

class Ejercicio8 : AppCompatActivity() {
        private val resultado =
            registerForActivityResult(
                ActivityResultContracts.StartActivityForResult()
            ){ respuesta ->


                if(respuesta.resultCode == RESULT_OK){

                    val nombre =
                        respuesta.data?.getStringExtra("nombre")


                    Toast.makeText(
                        this,
                        "Nombre recibido: $nombre",
                        Toast.LENGTH_SHORT
                    ).show()


                }else{

                    Toast.makeText(
                        this,
                        "Operación cancelada",
                        Toast.LENGTH_SHORT
                    ).show()

                }

            }

        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)

            setContentView(R.layout.activity_ejercicio8)


            val boton = findViewById<Button>(R.id.btnAbrir)


            boton.setOnClickListener {

                val intent = Intent(
                    this,
                   Activity8::class.java
                )

                resultado.launch(intent)

            }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}