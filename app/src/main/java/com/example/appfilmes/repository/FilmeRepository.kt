package com.example.appfilmes.repository

import com.example.appfilmes.data.dao.FilmeDao
import com.example.appfilmes.data.model.Filme


//abstração entre a lógica de negócios (viewmodel) e a fonte de dados (DAO)
class FilmeRepository(private val dao: FilmeDao) {
    fun listarFilmes() = dao.listarFilmes()
    suspend fun salvarFilme(filme: Filme) = dao.salvarFilme(filme)
    suspend fun atualizarFilme(filme: Filme) = dao.atualizarFilme(filme)
    suspend fun excluirFilme(filme: Filme) = dao.excluirFilme(filme)

}
