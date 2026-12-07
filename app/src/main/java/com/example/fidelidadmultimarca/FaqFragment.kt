package com.example.fidelidadmultimarca

import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.firebase.auth.EmailAuthProvider
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseUser

class FaqFragment : Fragment() {

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.fragment_faq, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // FAQ 1
        val cardFaq1 = view.findViewById<MaterialCardView>(R.id.cardFaq1)
        val layoutRespuesta1 = view.findViewById<LinearLayout>(R.id.layoutRespuesta1)
        cardFaq1.setOnClickListener { toggleVisibility(layoutRespuesta1) }

        // FAQ 2
        val cardFaq2 = view.findViewById<MaterialCardView>(R.id.cardFaq2)
        val layoutRespuesta2 = view.findViewById<LinearLayout>(R.id.layoutRespuesta2)
        cardFaq2.setOnClickListener { toggleVisibility(layoutRespuesta2) }

        // FAQ Eliminar Cuenta
        val cardFaqEliminar = view.findViewById<MaterialCardView>(R.id.cardFaqEliminar)
        val layoutRespuestaEliminar = view.findViewById<LinearLayout>(R.id.layoutRespuestaEliminar)
        cardFaqEliminar.setOnClickListener { toggleVisibility(layoutRespuestaEliminar) }

        // Botón Eliminar Cuenta (pide el correo y la contraseña antes de borrarla)
        val btnEliminarCuentaFaq = view.findViewById<MaterialButton>(R.id.btnEliminarCuentaFaq)
        btnEliminarCuentaFaq.setOnClickListener {
            mostrarDialogoEliminarCuenta()
        }
    }

    private fun toggleVisibility(view: View) {
        if (view.visibility == View.GONE) {
            view.visibility = View.VISIBLE
        } else {
            view.visibility = View.GONE
        }
    }

    // Diálogo de confirmación: el usuario escribe su correo (el de la sesión actual)
    // y su contraseña, que Firebase necesita para dejar borrar la cuenta
    private fun mostrarDialogoEliminarCuenta() {
        val usuario = FirebaseAuth.getInstance().currentUser
        val correoActual = usuario?.email
        if (usuario == null || correoActual == null) {
            Toast.makeText(requireContext(), "No hay ninguna sesión iniciada", Toast.LENGTH_SHORT).show()
            return
        }

        val inputCorreo = EditText(requireContext())
        inputCorreo.hint = "Escribe tu correo aquí"
        inputCorreo.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS

        val inputPassword = EditText(requireContext())
        inputPassword.hint = "Escribe tu contraseña"
        inputPassword.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD

        val layout = LinearLayout(requireContext())
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(50, 20, 50, 0)
        layout.addView(inputCorreo, LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT)
        layout.addView(inputPassword, LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT)

        MaterialAlertDialogBuilder(requireContext())
            .setTitle("¿Eliminar Cuenta?")
            .setMessage("Esta acción es irreversible. Para confirmar que eres tú, escribe tu correo electrónico ($correoActual) y tu contraseña:")
            .setView(layout)
            .setPositiveButton("ELIMINAR") { _, _ ->
                val correoEscrito = inputCorreo.text.toString().trim()
                val password = inputPassword.text.toString()

                if (!correoEscrito.equals(correoActual, ignoreCase = true)) {
                    Toast.makeText(requireContext(), "El correo no coincide. Operación cancelada.", Toast.LENGTH_LONG).show()
                } else if (password.isEmpty()) {
                    Toast.makeText(requireContext(), "Debes escribir tu contraseña. Operación cancelada.", Toast.LENGTH_LONG).show()
                } else {
                    eliminarCuenta(usuario, correoActual, password)
                }
            }
            .setNegativeButton("CANCELAR") { dialog, _ ->
                dialog.dismiss()
            }
            .show()
    }

    // Borra la cuenta de Firebase y vuelve al inicio de sesión sin ninguna sesión abierta
    private fun eliminarCuenta(usuario: FirebaseUser, correo: String, password: String) {
        // Contexto de la aplicación: las respuestas de Firebase llegan más tarde
        // y para entonces esta pantalla podría estar cerrada
        val contexto = requireContext().applicationContext
        val credencial = EmailAuthProvider.getCredential(correo, password)

        // 1. Volver a comprobar la contraseña (Firebase lo exige para borrar la cuenta)
        usuario.reauthenticate(credencial).addOnCompleteListener { tareaAuth ->
            if (!tareaAuth.isSuccessful) {
                val mensaje = if (tareaAuth.exception is FirebaseAuthInvalidCredentialsException) {
                    "Contraseña incorrecta. Operación cancelada."
                } else {
                    "No se pudo comprobar tu identidad: ${tareaAuth.exception?.message}"
                }
                Toast.makeText(contexto, mensaje, Toast.LENGTH_LONG).show()
                return@addOnCompleteListener
            }

            // 2. Borrar la cuenta, cerrar la sesión y volver al inicio de sesión
            usuario.delete().addOnCompleteListener { tareaBorrado ->
                if (tareaBorrado.isSuccessful) {
                    FirebaseAuth.getInstance().signOut()
                    Toast.makeText(contexto, "Cuenta eliminada correctamente", Toast.LENGTH_LONG).show()
                    val intent = Intent(contexto, LoginActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    contexto.startActivity(intent)
                } else {
                    Toast.makeText(contexto, "No se pudo eliminar la cuenta: ${tareaBorrado.exception?.message}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}