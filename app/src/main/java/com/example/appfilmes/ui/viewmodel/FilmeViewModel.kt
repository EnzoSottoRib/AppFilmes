package com.example.appfilmes.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import com.example.appfilmes.data.database.AppDatabase
import com.example.appfilmes.data.model.Filme
import com.example.appfilmes.repository.FilmeRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

//Viewmodel gerencia a lógica de negócios e o estado da UI para Filmes
class FilmeViewModel(app: Application) : AndroidViewModel(app) {

    private val db = Room.databaseBuilder(
        app, AppDatabase::class.java, "filmes.db"
    ).build()

    private val repo = FilmeRepository(db.filmeDao())

    val filmes = repo.listarFilmes()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(), emptyList())

    fun salvarFilme(titulo: String, diretor: String, ano: String) {
        viewModelScope.launch {
            repo.salvarFilme(Filme(titulo = titulo, diretor = diretor, ano = ano))
        }
    }

    fun atualizarFilme(filme: Filme) {
        viewModelScope.launch {
            repo.atualizarFilme(filme)
        }
    }

    fun excluirFilme(filme: Filme) {
        viewModelScope.launch {
            repo.excluirFilme(filme)
        }
    }

}
