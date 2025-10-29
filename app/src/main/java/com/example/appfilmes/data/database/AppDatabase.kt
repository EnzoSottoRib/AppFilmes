package com.example.appfilmes.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.appfilmes.data.dao.FilmeDao
import com.example.appfilmes.data.model.Filme

//define o banco de dados principal do room
@Database(entities = [Filme::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun filmeDao(): FilmeDao
}
