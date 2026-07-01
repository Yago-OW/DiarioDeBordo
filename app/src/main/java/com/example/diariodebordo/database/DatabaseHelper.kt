package com.example.diariodebordo.database

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.diariodebordo.model.Relatorio

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, "diario_bordo.db", null, 4) {

    override fun onCreate(db: SQLiteDatabase) {

        db.execSQL("""
            CREATE TABLE usuarios (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nome TEXT NOT NULL,
                email TEXT,
                senha TEXT NOT NULL
            )
        """.trimIndent())

        db.execSQL("""
        CREATE TABLE relatorios (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    data TEXT NOT NULL,
    obra TEXT NOT NULL,
    responsavel TEXT,
    clima TEXT,
    colaboradores INTEGER,
    atividades TEXT,
    materiais TEXT,
    equipamentos TEXT,
    ocorrencias TEXT,
    observacoes TEXT,
    fotoPath TEXT
)
    """.trimIndent())
    }

    fun inserirRelatorio(
        data: String,
        obra: String,
        responsavel: String,
        clima: String,
        colaboradores: Int,
        atividades: String,
        materiais: String,
        equipamentos: String,
        ocorrencias: String,
        observacoes: String,
        fotoPath: String
    ): Boolean {

        return try {

            val db = writableDatabase

            val values = ContentValues().apply {
                put("data", data)
                put("obra", obra)
                put("responsavel", responsavel)
                put("clima", clima)
                put("colaboradores", colaboradores)
                put("atividades", atividades)
                put("materiais", materiais)
                put("equipamentos", equipamentos)
                put("ocorrencias", ocorrencias)
                put("observacoes", observacoes)
                put("fotoPath", fotoPath)
            }

            val resultado = db.insert(
                "relatorios",
                null,
                values
            )

            resultado != -1L

        } catch (e: Exception) {

            e.printStackTrace()
            false
        }
    }

    fun atualizarRelatorio(relatorio: Relatorio): Boolean {

        return try {

            val db = writableDatabase

            val values = ContentValues().apply {
                put("data", relatorio.data)
                put("obra", relatorio.obra)
                put("responsavel", relatorio.responsavel)
                put("clima", relatorio.clima)
                put("colaboradores", relatorio.colaboradores)
                put("atividades", relatorio.atividades)
                put("materiais", relatorio.materiais)
                put("equipamentos", relatorio.equipamentos)
                put("ocorrencias", relatorio.ocorrencias)
                put("observacoes", relatorio.observacoes)
                put("fotoPath", relatorio.fotoPath)
            }

            val linhas = db.update(
                "relatorios",
                values,
                "id = ?",
                arrayOf(relatorio.id.toString())
            )

            linhas > 0

        } catch (e: Exception) {

            e.printStackTrace()
            false
        }
    }

    fun buscarRelatorioPorId(id: Int): Relatorio? {

        val db = readableDatabase

        val cursor = db.rawQuery(
            "SELECT * FROM relatorios WHERE id = ?",
            arrayOf(id.toString())
        )

        var relatorio: Relatorio? = null

        if (cursor.moveToFirst()) {

            relatorio = Relatorio(
                id = cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                data = cursor.getString(cursor.getColumnIndexOrThrow("data")),
                obra = cursor.getString(cursor.getColumnIndexOrThrow("obra")),
                responsavel = cursor.getString(cursor.getColumnIndexOrThrow("responsavel")) ?: "",
                clima = cursor.getString(cursor.getColumnIndexOrThrow("clima")) ?: "",
                colaboradores = cursor.getInt(cursor.getColumnIndexOrThrow("colaboradores")),
                atividades = cursor.getString(cursor.getColumnIndexOrThrow("atividades")) ?: "",
                materiais = cursor.getString(cursor.getColumnIndexOrThrow("materiais")) ?: "",
                equipamentos = cursor.getString(cursor.getColumnIndexOrThrow("equipamentos")) ?: "",
                ocorrencias = cursor.getString(cursor.getColumnIndexOrThrow("ocorrencias")) ?: "",
                observacoes = cursor.getString(cursor.getColumnIndexOrThrow("observacoes")) ?: "",
                fotoPath = cursor.getString(cursor.getColumnIndexOrThrow("fotoPath")) ?: ""
            )
        }

        cursor.close()

        return relatorio
    }

    fun listarRelatorios(): List<Relatorio> {

        val lista = mutableListOf<Relatorio>()

        val db = readableDatabase

        val cursor = db.rawQuery(
            "SELECT * FROM relatorios ORDER BY id DESC",
            null
        )

        if (cursor.moveToFirst()) {

            do {

                val relatorio = Relatorio(
                    id = cursor.getInt(
                        cursor.getColumnIndexOrThrow("id")
                    ),
                    data = cursor.getString(
                        cursor.getColumnIndexOrThrow("data")
                    ),
                    obra = cursor.getString(
                        cursor.getColumnIndexOrThrow("obra")
                    ),
                    responsavel = cursor.getString(
                        cursor.getColumnIndexOrThrow("responsavel")
                    ) ?: "",
                    clima = cursor.getString(
                        cursor.getColumnIndexOrThrow("clima")
                    ) ?: "",
                    colaboradores = cursor.getInt(
                        cursor.getColumnIndexOrThrow("colaboradores")
                    ),
                    atividades = cursor.getString(
                        cursor.getColumnIndexOrThrow("atividades")
                    ) ?: "",
                    materiais = cursor.getString(
                        cursor.getColumnIndexOrThrow("materiais")
                    ) ?: "",
                    equipamentos = cursor.getString(
                        cursor.getColumnIndexOrThrow("equipamentos")
                    ) ?: "",
                    ocorrencias = cursor.getString(
                        cursor.getColumnIndexOrThrow("ocorrencias")
                    ) ?: "",
                    observacoes = cursor.getString(
                        cursor.getColumnIndexOrThrow("observacoes")
                    ) ?: "",
                    fotoPath = cursor.getString(
                        cursor.getColumnIndexOrThrow("fotoPath")
                    ) ?: ""
                )

                lista.add(relatorio)

            } while (cursor.moveToNext())
        }

        cursor.close()

        return lista
    }

    fun excluirRelatorio(id: Int): Boolean {

        val db = writableDatabase

        val resultado = db.delete(
            "relatorios",
            "id = ?",
            arrayOf(id.toString())
        )

        return resultado > 0
    }

    override fun onUpgrade(
        db: SQLiteDatabase,
        oldVersion: Int,
        newVersion: Int
    ) {
        db.execSQL("DROP TABLE IF EXISTS relatorios")
        db.execSQL("DROP TABLE IF EXISTS usuarios")
        onCreate(db)
    }
}