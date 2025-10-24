package com.example.meditrackappv100.ui

import android.app.Activity
import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.meditrackappv100.R
import com.example.meditrackappv100.data.ListaDao
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

class DetalleActivity : AppCompatActivity() {

    private lateinit var tvFechaDetalle: TextView
    private lateinit var tvHoraDetalle: TextView
    private lateinit var tvNombreDetalle: TextView
    private lateinit var tvEdadDetalle: TextView
    private lateinit var tvAlturaDetalle: TextView
    private lateinit var tvPresionDetalle: TextView
    private lateinit var tvComentarioDetalle: TextView
    private lateinit var tvIMCDetalle: TextView
    private lateinit var tvClasificacionDetalle: TextView
    private lateinit var btnEliminarRegistro: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detalle)

        // Vincular vistas
        tvFechaDetalle = findViewById(R.id.tvFechaDetalle)
        tvHoraDetalle = findViewById(R.id.tvHoraDetalle)
        tvNombreDetalle = findViewById(R.id.tvNombreDetalle)
        tvEdadDetalle = findViewById(R.id.tvEdadDetalle)
        tvAlturaDetalle = findViewById(R.id.tvAlturaDetalle)
        tvPresionDetalle = findViewById(R.id.tvPresionDetalle)
        tvComentarioDetalle = findViewById(R.id.tvComentarioDetalle)
        tvIMCDetalle = findViewById(R.id.tvIMCDetalle)
        tvClasificacionDetalle = findViewById(R.id.tvClasificacionDetalle)
        btnEliminarRegistro = findViewById(R.id.btnEliminarRegistro)

        val idMedico = intent.getLongExtra("registro_id", -1L)
        if (idMedico == -1L) {
            Toast.makeText(this, "Error: registro no válido", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        val dao = ListaDao(this)
        val registro = dao.obtenerPorId(idMedico)
        if (registro == null) {
            Toast.makeText(this, "Registro no encontrado", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        mostrarDatos(registro)

        btnEliminarRegistro.setOnClickListener {
            mostrarDialogoConfirmacion(idMedico)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun mostrarDatos(registro: com.example.meditrackappv100.entity.medico) {

        val sdfFecha = SimpleDateFormat("dd/MM/yyyy", Locale("es", "PE"))
        val sdfHora = SimpleDateFormat("HH:mm", Locale("es", "PE"))
        sdfFecha.timeZone = TimeZone.getTimeZone("America/Lima")
        sdfHora.timeZone = TimeZone.getTimeZone("America/Lima")

        val fecha = sdfFecha.format(Date(registro.fechaRegistro))
        val hora = sdfHora.format(Date(registro.fechaRegistro))

        tvFechaDetalle.text = "Fecha: $fecha"
        tvHoraDetalle.text = "Hora: $hora"
        tvNombreDetalle.text = registro.nombreCompleto
        tvEdadDetalle.text = registro.edad.toString()
        tvAlturaDetalle.text = "${registro.alturaM} m"
        tvPresionDetalle.text = registro.presionArterial
        tvComentarioDetalle.text = registro.comentario
        tvIMCDetalle.text = String.format("%.2f", registro.imc)

        val clasificacion = when {
            registro.imc < 18.5 -> "Bajo peso"
            registro.imc < 25.0 -> "Peso normal"
            registro.imc < 30.0 -> "Sobrepeso"
            else -> "Obesidad"
        }
        tvClasificacionDetalle.text = clasificacion
    }

    private fun mostrarDialogoConfirmacion(id: Long) {
        AlertDialog.Builder(this)
            .setTitle("Eliminar Registro")
            .setMessage("¿Está seguro de eliminar este registro?\nLos datos se eliminarán permanentemente.")
            .setPositiveButton("Eliminar") { _, _ -> eliminarRegistro(id) }
            .setNegativeButton("Cancelar", null)
            .setCancelable(false)
            .show()
    }

    private fun eliminarRegistro(id: Long) {
        val dao = ListaDao(this)
        if (dao.eliminar(id) > 0) {
            Toast.makeText(this, "Registro eliminado correctamente", Toast.LENGTH_SHORT).show()
            setResult(Activity.RESULT_OK)
            finish()
        } else {
            Toast.makeText(this, "Error al eliminar", Toast.LENGTH_SHORT).show()
        }
    }
}