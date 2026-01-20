package com.ferstacks.listatelefonica.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.ferstacks.listatelefonica.database.dao.ContactDAO
import com.ferstacks.listatelefonica.model.Contact

@Database(entities = [Contact::class], version = 1)
abstract class DatabaseHelper : RoomDatabase() {
    abstract fun contactDao(): ContactDAO

    companion object{
        private lateinit var INSTANCE: DatabaseHelper

        fun getDatabase(context: Context): DatabaseHelper{
            if (!::INSTANCE.isInitialized) {
                synchronized(DatabaseHelper::class.java){
                    INSTANCE = Room.databaseBuilder(context, DatabaseHelper::class.java, "database")
                        .allowMainThreadQueries()
                        .build()
                }
            }
            return INSTANCE
        }
    }
}