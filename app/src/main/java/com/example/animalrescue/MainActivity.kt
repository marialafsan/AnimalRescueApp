package com.example.animalrescue

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var btnGatos: Button
    private lateinit var btnPerros: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        inicializarComponentes()
        btnGatos.setOnClickListener {
            val intent = Intent(this, ActivityCats::class.java)
            startActivity(intent)
        }
        btnPerros.setOnClickListener {
            val intent = Intent(this, ActivityDogs::class.java)
            startActivity(intent)
        }

    }

    private fun inicializarComponentes() {
        btnGatos = findViewById(R.id.btn_gatos)
        btnPerros = findViewById(R.id.btn_perros)

    }
}