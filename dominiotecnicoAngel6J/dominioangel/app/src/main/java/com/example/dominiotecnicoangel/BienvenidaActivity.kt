package com.example.dominioAngel

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.dominioAngel.databinding.ActivityBienvenidaBinding

class BienvenidaActivity : AppCompatActivity() {

    private lateinit var ui: ActivityBienvenidaBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        ui = ActivityBienvenidaBinding.inflate(layoutInflater)
        setContentView(ui.root)

        val nombreRecibido = intent.getStringExtra("nombre_usuario") ?: "Usuario"
        ui.textoSaludo.text = "Bienvenido:\n$nombreRecibido"

        ui.btnCerrarSesion.setOnClickListener { finish() }
    }
}
