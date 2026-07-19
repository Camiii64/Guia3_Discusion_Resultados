package com.example.guia3ejercicio2

import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var etNombres: EditText
    private lateinit var etApellidos: EditText
    private lateinit var etCorreo: EditText
    private lateinit var etTelefono: EditText
    private lateinit var etEdad: EditText
    private lateinit var btnValidar: Button
    private lateinit var tvResultado: TextView

    private var resultado: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etNombres = findViewById(R.id.etNombres)
        etApellidos = findViewById(R.id.etApellidos)
        etCorreo = findViewById(R.id.etCorreo)
        etTelefono = findViewById(R.id.etTelefono)
        etEdad = findViewById(R.id.etEdad)
        btnValidar = findViewById(R.id.btnValidar)
        tvResultado = findViewById(R.id.tvResultado)

        lifecycle.addObserver(MyLifeCycleObserver("MainActivity"))

        btnValidar.setOnClickListener {
            validarInformacion()
        }

        savedInstanceState?.let {
            etNombres.setText(it.getString(KEY_NOMBRES, ""))
            etApellidos.setText(it.getString(KEY_APELLIDOS, ""))
            etCorreo.setText(it.getString(KEY_CORREO, ""))
            etTelefono.setText(it.getString(KEY_TELEFONO, ""))
            etEdad.setText(it.getString(KEY_EDAD, ""))
            resultado = it.getString(KEY_RESULTADO, "")
            tvResultado.text = resultado
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString(KEY_NOMBRES, etNombres.text.toString())
        outState.putString(KEY_APELLIDOS, etApellidos.text.toString())
        outState.putString(KEY_CORREO, etCorreo.text.toString())
        outState.putString(KEY_TELEFONO, etTelefono.text.toString())
        outState.putString(KEY_EDAD, etEdad.text.toString())
        outState.putString(KEY_RESULTADO, resultado)
    }

    private fun validarInformacion() {
        val nombres = etNombres.text.toString().trim()
        val apellidos = etApellidos.text.toString().trim()
        val correo = etCorreo.text.toString().trim()
        val telefono = etTelefono.text.toString().trim()
        val edadTexto = etEdad.text.toString().trim()

        if (nombres.isEmpty() || apellidos.isEmpty() || correo.isEmpty() || telefono.isEmpty() || edadTexto.isEmpty()) {
            mostrarResultado("Debe completar todos los campos.")
            return
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            mostrarResultado("El correo electronico ingresado no es valido.")
            return
        }

        val edad = edadTexto.toIntOrNull()
        if (edad == null || edad < 0) {
            mostrarResultado("La edad debe ser un valor numerico valido.")
            return
        }

        val mayoriaEdad = if (edad >= 18) "Es mayor de edad." else "No es mayor de edad."
        mostrarResultado(
            """
            Resumen de informacion:
            Nombres: $nombres
            Apellidos: $apellidos
            Correo: $correo
            Telefono: $telefono
            Edad: $edad
            Resultado: $mayoriaEdad
            """.trimIndent()
        )
    }

    private fun mostrarResultado(mensaje: String) {
        resultado = mensaje
        tvResultado.text = resultado
        Toast.makeText(this, resultado.lines().first(), Toast.LENGTH_SHORT).show()
    }

    companion object {
        private const val KEY_NOMBRES = "NOMBRES"
        private const val KEY_APELLIDOS = "APELLIDOS"
        private const val KEY_CORREO = "CORREO"
        private const val KEY_TELEFONO = "TELEFONO"
        private const val KEY_EDAD = "EDAD"
        private const val KEY_RESULTADO = "RESULTADO"
    }
}
