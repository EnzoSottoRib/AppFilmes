package com.example.appfilmes.data.dao

import androidx.room.*
import com.example.appfilmes.data.model.Filme
import kotlinx.coroutines.flow.Flow

//Define como o app vai interagir com a tabela 'filmes" do banco
@Dao
interface FilmeDao {
    //lista todos os filmes
    @Query("SELECT * FROM filmes ORDER BY id DESC")
    fun listarFilmes(): Flow<List<Filme>>

    //salva um filme novo
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun salvarFilme(filme: Filme)

    //atualiza o filme
    @Update
    suspend fun atualizarFilme(filme: Filme)

    //exclui o filme
    @Delete
    suspend fun excluirFilme(filme: Filme)

}
