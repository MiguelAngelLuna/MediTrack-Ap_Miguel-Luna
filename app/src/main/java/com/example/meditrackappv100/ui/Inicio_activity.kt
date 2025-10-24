package com.example.meditrackappv100.ui

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.meditrackappv100.R
import com.example.meditrackappv100.adapter.ListaAdapter
import com.example.meditrackappv100.data.ListaDao
import com.google.android.material.floatingactionbutton.FloatingActionButton

class Inicio_activity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ListaAdapter

    private val registrarRegistro = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            recargarRegistros()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_lista)

        recyclerView = findViewById(R.id.rvListado)
        recyclerView.layoutManager = LinearLayoutManager(this)

        recargarRegistros()

        val fabAgregar = findViewById<FloatingActionButton>(R.id.fabAgregar)
        fabAgregar.setOnClickListener {
            val intent = Intent(this, RegistroActivity::class.java)
            registrarRegistro.launch(intent)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun recargarRegistros() {
        val dao = ListaDao(this)
        val registros = dao.obtenerTodos()
        adapter = ListaAdapter(registros)

        adapter.setOnItemClickListener { registro ->
            val intent = Intent(this, DetalleActivity::class.java)
            intent.putExtra("registro_id", registro.id)
            detalleLauncher.launch(intent)
        }

        recyclerView.adapter = adapter
    }

    private val detalleLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            recargarRegistros()
        }
    }
}