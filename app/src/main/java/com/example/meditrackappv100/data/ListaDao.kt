package com.example.meditrackappv100.data

import android.content.ContentValues
import android.content.Context
import com.example.meditrackappv100.entity.medico

class ListaDao (context: Context) {
    private val dbHelper = AppDatabaseHelper (context)

    //---------------REGISTRAR-------------------------
    fun insertar(lista: medico): Long {
        val db = dbHelper.writableDatabase
        val valores = ContentValues().apply {
            put("fecha_registro", lista.fechaRegistro)
            put("nombre_completo", lista.nombreCompleto)
            put("edad", lista.edad)
            put("peso", lista.pesoKg)
            put("altura", lista.alturaM)
            put("imc", lista.imc)
            put("presion_arterial", lista.presionArterial)
            put("comentario", lista.comentario)
        }
        return db.insert("medico", null, valores)
    }

    //---------------LISTA-------------------------
    fun obtenerTodos(): List<medico> {
        val db = dbHelper.readableDatabase
        val lista = mutableListOf<medico>()
        val cursor = db.query("medico", null, null, null, null, null, "fecha_registro DESC")

        with(cursor) {
            while (moveToNext()) {
                val id = getLong(getColumnIndexOrThrow("id_medico"))
                val nombreCompleto = getString(getColumnIndexOrThrow("nombre_completo"))
                val edad = getInt(getColumnIndexOrThrow("edad"))
                val pesoKg = getDouble(getColumnIndexOrThrow("peso"))
                val alturaM = getDouble(getColumnIndexOrThrow("altura"))
                val presionArterial = getString(getColumnIndexOrThrow("presion_arterial")) ?: ""
                val comentario = getString(getColumnIndexOrThrow("comentario")) ?: ""
                val imc = getDouble(getColumnIndexOrThrow("imc"))
                val fechaRegistro = getLong(getColumnIndexOrThrow("fecha_registro"))

                lista.add(medico(id, nombreCompleto, edad, pesoKg, alturaM, presionArterial, comentario, imc, fechaRegistro))
            }
            close()
        }
        return lista
    }

    //---------------DETALLE-------------------------

    fun obtenerPorId(idMedico: Long): medico? {
        val db = dbHelper.readableDatabase
        val cursor = db.query(
            "medico",
            null,
            "id_medico = ?",
            arrayOf(idMedico.toString()),
            null, null, null
        )

        var registro: medico? = null
        if (cursor.moveToFirst()) {
            registro = medico(
                id = cursor.getLong(cursor.getColumnIndexOrThrow("id_medico")),
                nombreCompleto = cursor.getString(cursor.getColumnIndexOrThrow("nombre_completo")),
                edad = cursor.getInt(cursor.getColumnIndexOrThrow("edad")),
                pesoKg = cursor.getDouble(cursor.getColumnIndexOrThrow("peso")),
                alturaM = cursor.getDouble(cursor.getColumnIndexOrThrow("altura")),
                presionArterial = cursor.getString(cursor.getColumnIndexOrThrow("presion_arterial")) ?: "",
                comentario = cursor.getString(cursor.getColumnIndexOrThrow("comentario")) ?: "",
                imc = cursor.getDouble(cursor.getColumnIndexOrThrow("imc")),
                fechaRegistro = cursor.getLong(cursor.getColumnIndexOrThrow("fecha_registro"))
            )
        }
        cursor.close()
        return registro
    }

    //---------------ELIMINAR-------------------------
    fun eliminar(idMedico: Long): Int {
        val db = dbHelper.writableDatabase
        return db.delete("medico", "id_medico = ?", arrayOf(idMedico.toString()))
    }
}