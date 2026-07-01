package com.example.diariodebordo.model

data class Relatorio(
    val id: Int,
    val data: String,
    val obra: String,
    val responsavel: String,
    val clima: String,
    val colaboradores: Int,
    val atividades: String,
    val materiais: String,
    val equipamentos: String,
    val ocorrencias: String,
    val observacoes: String,
    val fotoPath: String
)