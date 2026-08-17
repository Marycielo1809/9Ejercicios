package com.example.a10ejercicios

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.widget.Toolbar

class Ejercicio9 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_ejercicio9)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)

        setSupportActionBar(toolbar)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {

        menuInflater.inflate(R.menu.menu, menu)

        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {

        when (item.itemId) {

            android.R.id.home -> {

                finish()

                return true
            }

            R.id.opcion_inicio -> {

                Toast.makeText(this, "Inicio", Toast.LENGTH_SHORT).show()

                return true
            }

            R.id.opcion_perfil -> {

                Toast.makeText(this, "Perfil", Toast.LENGTH_SHORT).show()

                return true
            }

            R.id.opcion_configuracion -> {

                Toast.makeText(this, "Configuración", Toast.LENGTH_SHORT).show()

                return true
            }

        }

        return super.onOptionsItemSelected(item)

    }
}