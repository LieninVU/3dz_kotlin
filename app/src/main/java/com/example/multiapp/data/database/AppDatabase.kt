package com.example.multiapp.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.multiapp.data.database.dao.UserDao
import com.example.multiapp.data.database.entity.UserEntity

@Database(entities = [UserEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
}
