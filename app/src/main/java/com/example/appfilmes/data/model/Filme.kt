package com.example.appfilmes.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

//Define nossa classe filme
@Entity(tableName = "filmes")
data class Filme(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val titulo: String,
    val diretor: String,
    val ano: String
)
