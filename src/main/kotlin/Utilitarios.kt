package org.example

object Utilitarios{

    fun calcularResumoFinanceiro(lancamentos:List<Lancamento>):Pair<Double,Double>{
        val (entradas,saidas) = lancamentos
            .filter{e ->!e.cancelado}
            .partition{e -> e.entrada}

        val valorTotalEntradas = entradas.sumOf { e -> e.valor }
        val valorTotalSaidas = saidas.sumOf{e -> e.valor}

        return Pair(valorTotalEntradas,valorTotalSaidas)
    }
    fun gastosRelevantesPorCategoria(lancamentos:List<Lancamento>): Map<Categorias, Double>{
        val lancamentoPorCategoria = lancamentos
            .filter{e -> !e.entrada}
            .groupBy{e -> e.categoria}

        val valorTotalPorCategoria =lancamentoPorCategoria
            .mapValues{v -> v.value.sumOf{e ->e.valor}}.toSortedMap()

        return valorTotalPorCategoria
    }
    fun buscarPorNome(lancamentos:List<Lancamento>, nome:String?){

        nome?.let{
            val lancamentoEspecifico = lancamentos.find{e -> e.descricao.contains(nome,true)} ?: lancamentos
            println(lancamentoEspecifico)
        }?: println(lancamentos)

    }
}