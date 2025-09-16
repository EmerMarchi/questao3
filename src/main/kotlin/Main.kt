package org.example

//Emerson Jean e Guilherme de Castro
fun main() {
   Banco.salvar(Pessoa(1,"Ana"))
    Banco.salvar(Pessoa(2,"Joao"))
    Banco.salvar(Pessoa(3,"Pedro"))
    println("Pessoas")
    Banco.listarTodas().forEach { println(it.nome) }

    println("buscando")
    val resultado = Banco.buscarPorNome("A")
    resultado.forEach { println(it.nome) }
}

object Banco {
    val pesssoas = mutableListOf<Pessoa>()
     fun salvar(pessoa: Pessoa){
         pesssoas.add(pessoa)
     }
    fun listarTodas(): List<Pessoa> = pesssoas

    fun buscarPorNome(termo:String): List<Pessoa> {
        return pesssoas.filter { it.nome.contains(termo, ignoreCase = true) }
    }

}

