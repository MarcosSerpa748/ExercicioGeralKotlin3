package org.example

data class Lancamento(
    val id: Int,
    val descricao:String,
    val categoria: Categorias,
    val valor:Double,
    val entrada:Boolean,
    val cancelado: Boolean)