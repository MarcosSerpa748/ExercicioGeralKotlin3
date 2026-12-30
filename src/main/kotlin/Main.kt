package org.example

fun main() {

    val listaFilmes = listOf(
        Lancamento(3,"Star Wars",Categorias.FICCAOCIENTIFICA,15.99,false,true),
        Lancamento(7,"Aegons's Conquest",Categorias.FICCAOMEDIEVAL,20.99,true,false),
        Lancamento(1,"Sonic",Categorias.INFANTIL,1.59,false,true),
        Lancamento(5,"Dragon ball",Categorias.ANIME,50.99,true,false),
        Lancamento(10,"Matrix", Categorias.FICCAOCIENTIFICA,89.99,false,true),
        Lancamento(4,"One Piece",Categorias.ANIME,2.99,true,false),
        Lancamento(8,"The king",Categorias.HISTORICO,6.99,false,true),
        Lancamento(16,"House of the dragon",Categorias.FICCAOMEDIEVAL,35.99,true,false),
        Lancamento(20,"Assassin's Creed",Categorias.FICCAOCIENTIFICA,40.99,false,true)
    )
    Utilitarios.buscarPorNome(listaFilmes,"the King")

    val(entradas,saidas) = Utilitarios.calcularResumoFinanceiro(listaFilmes)

    println(entradas)
    println(saidas)

    val gastoPorCategorias = Utilitarios.gastosRelevantesPorCategoria(listaFilmes)

    gastoPorCategorias.forEach{m ->
        println("Categoria:${m.key}\nValor total arrecadado:R$${m.value}")
        println()
    }
}