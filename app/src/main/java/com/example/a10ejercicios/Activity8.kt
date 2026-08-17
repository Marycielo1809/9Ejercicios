package com.example.a10ejercicios

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import android.widget.Button
import android.widget.EditText

class Activity8 : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_8)


        val nombre = findViewById<EditText>(R.id.etNombre)

        val enviar = findViewById<Button>(R.id.btnEnviar)

        val cancelar = findViewById<Button>(R.id.btnCancelar)



        enviar.setOnClickListener {


            val datos = Intent()

            datos.putExtra(
                "nombre",
                nombre.text.toString()
            )


            setResult(
                RESULT_OK,
                datos
            )

            finish()

        }



        cancelar.setOnClickListener {


            setResult(
                RESULT_CANCELED
            )

            finish()


        }
    }
}