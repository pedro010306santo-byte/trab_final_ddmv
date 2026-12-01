package com.example.planejadorestudos

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

data class PlanoEstudo(
    val disciplina: String,
    val minutos: Int,
    val foco: Boolean,
    val prioridade: String,
    val tarefas: String,
    val blocos: Int,
    val pausaMinutos: Int,
    val totalMinutos: Int
)

class BancoEstudos(context: Context) : SQLiteOpenHelper(context, "estudos.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE planos_estudo (
                _id INTEGER PRIMARY KEY,
                disciplina TEXT NOT NULL,
                minutos INTEGER NOT NULL CHECK (minutos > 0),
                foco INTEGER NOT NULL CHECK (foco IN (0, 1)),
                prioridade TEXT NOT NULL,
                tarefas TEXT NOT NULL,
                blocos INTEGER NOT NULL CHECK (blocos > 0),
                pausa_minutos INTEGER NOT NULL CHECK (pausa_minutos >= 0),
                total_minutos INTEGER NOT NULL CHECK (total_minutos = minutos + pausa_minutos)
            )
            """.trimIndent()
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        error("Migração do banco de dados não implementada")
    }

    fun salvar(plano: PlanoEstudo): Long {
        val valores = ContentValues().apply {
            put("disciplina", plano.disciplina)
            put("minutos", plano.minutos)
            put("foco", if (plano.foco) 1 else 0)
            put("prioridade", plano.prioridade)
            put("tarefas", plano.tarefas)
            put("blocos", plano.blocos)
            put("pausa_minutos", plano.pausaMinutos)
            put("total_minutos", plano.totalMinutos)
        }
        return writableDatabase.insert("planos_estudo", null, valores)
    }

    fun listar(): List<PlanoEstudo> {
        val colunas = arrayOf(
            "disciplina", "minutos", "foco", "prioridade", "tarefas",
            "blocos", "pausa_minutos", "total_minutos"
        )
        return readableDatabase.query(
            "planos_estudo", colunas, null, null, null, null, "_id DESC"
        ).use { cursor ->
            buildList {
                while (cursor.moveToNext()) {
                    add(
                        PlanoEstudo(
                            disciplina = cursor.getString(0),
                            minutos = cursor.getInt(1),
                            foco = cursor.getInt(2) == 1,
                            prioridade = cursor.getString(3),
                            tarefas = cursor.getString(4),
                            blocos = cursor.getInt(5),
                            pausaMinutos = cursor.getInt(6),
                            totalMinutos = cursor.getInt(7)
                        )
                    )
                }
            }
        }
    }
}
