package com.tugasproject.absensi.database

import androidx.room.Database
import com.tugasproject.absensi.model.ModelDatabase
import androidx.room.RoomDatabase
import com.tugasproject.absensi.database.dao.DatabaseDao

@Database(entities = [ModelDatabase::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun databaseDao(): DatabaseDao?
}