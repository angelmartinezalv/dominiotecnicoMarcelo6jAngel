package com.example.dominioAngel

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.dominioAngel.databinding.ActivityMainBinding

// Almacén de sesión: guarda nombre, correo y contraseña de cada usuario registrado
val registroSesion = mutableListOf<Triple<String, String, String>>()

class MainActivity : AppCompatActivity() {

    private lateinit var ui: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        ui = ActivityMainBinding.inflate(layoutInflater)
        setContentView(ui.root)

        inicializarUsuariosPrueba()
        configurarBotones()

        if (savedInstanceState == null) {
            mostrarFragmento(LoginFragment())
        }
    }

    private fun inicializarUsuariosPrueba() {
        if (registroSesion.isNotEmpty()) return
        listOf(
            Triple("Angel Enrique Martinez Alvarez 6J", "angel@mail.com", "1234")
        ).forEach { registroSesion.add(it) }
    }

    private fun configurarBotones() {
        ui.btnMostrarLogin.setOnClickListener    { mostrarFragmento(LoginFragment())    }
        ui.btnMostrarRegistro.setOnClickListener { mostrarFragmento(RegistroFragment()) }
    }

    private fun mostrarFragmento(fragmento: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.contenedorFragments, fragmento)
            .commit()
    }
}
