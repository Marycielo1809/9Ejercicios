package com.example.a10ejercicios

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class Ejercicio7 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ejercicio7)

        val correo = findViewById<EditText>(R.id.etCorreo)
        val password = findViewById<EditText>(R.id.etPassword)
        val boton = findViewById<Button>(R.id.btnLogin)


        boton.setOnClickListener {

            if(correo.text.isEmpty() || password.text.isEmpty()){

                Toast.makeText(
                    this,
                    "Complete los campos",
                    Toast.LENGTH_SHORT
                ).show()

            }else{

                Toast.makeText(
                    this,
                    "Login correcto",
                    Toast.LENGTH_SHORT
                ).show()

            }

        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}