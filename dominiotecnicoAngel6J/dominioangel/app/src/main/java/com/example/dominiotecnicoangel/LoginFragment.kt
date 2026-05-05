package com.example.dominioAngel

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.dominioAngel.databinding.FragmentLoginBinding

class LoginFragment : Fragment() {

    private var _ui: FragmentLoginBinding? = null
    private val ui get() = _ui!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _ui = FragmentLoginBinding.inflate(inflater, container, false)
        return ui.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        ui.btnEntrar.setOnClickListener { procesarInicioSesion() }
    }

    private fun procesarInicioSesion() {
        val correo = ui.inputCorreoLogin.text.toString().trim()
        val clave  = ui.inputPasswordLogin.text.toString()

        if (correo.isEmpty() || clave.isEmpty()) {
            mostrarMensaje("Completa todos los campos")
            return
        }

        val coincidencia = registroSesion.firstOrNull { (_, c, p) ->
            c == correo && p == clave
        }

        if (coincidencia != null) {
            abrirPantallaBienvenida(coincidencia.first)
        } else {
            mostrarMensaje("Correo o contraseña incorrectos")
        }
    }

    private fun abrirPantallaBienvenida(nombreUsuario: String) {
        val destino = Intent(requireContext(), BienvenidaActivity::class.java).apply {
            putExtra("nombre_usuario", nombreUsuario)
        }
        startActivity(destino)
    }

    private fun mostrarMensaje(texto: String) {
        Toast.makeText(requireContext(), texto, Toast.LENGTH_SHORT).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _ui = null
    }
}
