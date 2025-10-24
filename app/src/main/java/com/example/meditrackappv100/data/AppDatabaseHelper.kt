package com.example.meditrackappv100.data

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class AppDatabaseHelper (context: Context) : SQLiteOpenHelper(context, "medico.db", null, 1) {
    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("""
            CREATE TABLE medico (
                id_medico INTEGER PRIMARY KEY AUTOINCREMENT,
                nombre_completo TEXT NOT NULL,
                edad INTEGER NOT NULL,
                peso REAL NOT NULL,
                altura REAL NOT NULL,
                presion_arterial TEXT,
                comentario TEXT,
                imc REAL NOT NULL,
                fecha_registro INTEGER NOT NULL
            )
        """.trimIndent())
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS medico")
        onCreate(db)
    }
}