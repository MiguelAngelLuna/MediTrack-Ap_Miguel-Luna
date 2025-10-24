package com.example.meditrackappv100.ui

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.meditrackappv100.R
import com.example.meditrackappv100.data.ListaDao
import com.example.meditrackappv100.entity.medico
import com.google.android.material.textfield.TextInputEditText
import android.app.Activity
import android.app.AlertDialog

class RegistroActivity : AppCompatActivity() {

    private lateinit var tietNombre: TextInputEditText
    private lateinit var tietEdad: TextInputEditText
    private lateinit var tietPeso: TextInputEditText
    private lateinit var tietAltura: TextInputEditText
    private lateinit var tietPresion: TextInputEditText
    private lateinit var tietComentario: TextInputEditText
    private lateinit var btnGuardar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_registro)

        tietNombre = findViewById(R.id.tietNombreCompleto)
        tietEdad = findViewById(R.id.tietEdad)
        tietPeso = findViewById(R.id.tietPeso)
        tietAltura = findViewById(R.id.tietAltura)
        tietPresion = findViewById(R.id.tietArterial)
        tietComentario = findViewById(R.id.tietComentario)
        btnGuardar = findViewById(R.id.btnGuardar)

        btnGuardar.setOnClickListener {
            guardarRegistro()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun guardarRegistro() {
        val nombre = tietNombre.text.toString().trim()
        val edadStr = tietEdad.text.toString().trim()
        val pesoStr = tietPeso.text.toString().trim()
        val alturaStr = tietAltura.text.toString().trim()
        val presion = tietPresion.text.toString().trim()
        val comentario = tietComentario.text.toString().trim()

        if (nombre.isEmpty() || edadStr.isEmpty() || pesoStr.isEmpty() || alturaStr.isEmpty()) {
            Toast.makeText(this, "Por favor, complete todos los campos obligatorios", Toast.LENGTH_SHORT).show()
            return
        }

        val edad = edadStr.toIntOrNull() ?: run {
            Toast.makeText(this, "Edad inválida", Toast.LENGTH_SHORT).show()
            return
        }

        val peso = pesoStr.toDoubleOrNull() ?: run {
            Toast.makeText(this, "Peso inválido", Toast.LENGTH_SHORT).show()
            return
        }

        val altura = alturaStr.toDoubleOrNull() ?: run {
            Toast.makeText(this, "Altura inválida", Toast.LENGTH_SHORT).show()
            return
        }

        if (altura <= 0) {
            Toast.makeText(this, "La altura debe ser mayor a 0", Toast.LENGTH_SHORT).show()
            return
        }

        val imc = peso / (altura * altura)

        val fechaRegistro = System.currentTimeMillis()

        val registro = medico(
            id = 0,
            nombreCompleto = nombre,
            edad = edad,
            pesoKg = peso,
            alturaM = altura,
            presionArterial = presion,
            comentario = comentario,
            imc = imc,
            fechaRegistro = fechaRegistro
        )

        val dao = ListaDao(this)
        val resultado = dao.insertar(registro)

        if (resultado != -1L) {
            val dialogView = layoutInflater.inflate(R.layout.dialog_registro, null)
            val alertDialog = AlertDialog.Builder(this)
                .setView(dialogView)
                .setCancelable(false)
                .create()

            val btnEntendido = dialogView.findViewById<Button>(R.id.btnEntendido)
            btnEntendido.setOnClickListener {
                setResult(Activity.RESULT_OK)
                finish()
                alertDialog.dismiss()
            }
            alertDialog.show()
        } else {
            Toast.makeText(this, "Error al guardar", Toast.LENGTH_SHORT).show()
        }
    }
}