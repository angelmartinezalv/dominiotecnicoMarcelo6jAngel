package com.example.dominioAngel

import android.os.Bundle
import android.util.Patterns
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.dominioAngel.databinding.FragmentRegistroBinding

class RegistroFragment : Fragment() {

    private var _ui: FragmentRegistroBinding? = null
    private val ui get() = _ui!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _ui = FragmentRegistroBinding.inflate(inflater, container, false)
        return ui.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        ui.btnGuardarUsuario.setOnClickListener { intentarRegistro() }
    }

    private fun intentarRegistro() {
        val nombre  = ui.inputNombreReg.text.toString().trim()
        val correo  = ui.inputCorreoReg.text.toString().trim()
        val clave   = ui.inputPasswordReg.text.toString()

        val error = validarCampos(nombre, correo, clave)
        if (error != null) {
            mostrarMensaje(error)
            return
        }

        val correoOcupado = registroSesion.any { it.second == correo }
        if (correoOcupado) {
            mostrarMensaje("Ese correo ya está registrado")
            return
        }

        registroSesion.add(Triple(nombre, correo, clave))
        mostrarMensaje("¡Registro exitoso, $nombre!", largo = true)
        limpiarFormulario()
    }

    private fun validarCampos(nombre: String, correo: String, clave: String): String? = when {
        nombre.isEmpty()                                   -> "Escribe tu nombre"
        correo.isEmpty()                                   -> "Escribe tu correo"
        !Patterns.EMAIL_ADDRESS.matcher(correo).matches() -> "El correo no tiene formato válido"
        clave.length < 4                                   -> "La contraseña debe tener al menos 4 caracteres"
        else                                               -> null
    }

    private fun limpiarFormulario() {
        ui.inputNombreReg.text?.clear()
        ui.inputCorreoReg.text?.clear()
        ui.inputPasswordReg.text?.clear()
    }

    private fun mostrarMensaje(texto: String, largo: Boolean = false) {
        val duracion = if (largo) Toast.LENGTH_LONG else Toast.LENGTH_SHORT
        Toast.makeText(requireContext(), texto, duracion).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _ui = null
    }
}
