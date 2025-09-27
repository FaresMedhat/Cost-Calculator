package com.example.costcalculator.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.costcalculator.pojo.UsersDao
@Database(entities = [Users::class], version = 3, exportSchema = false)
abstract class DataBaseOfUsers : RoomDatabase() {
    abstract fun passengrsDao():UsersDao

    companion object{
        fun getInstance(context: Context):DataBaseOfUsers {
            val instance = Room.databaseBuilder(
                context.applicationContext,
                DataBaseOfUsers::class.java,
                "passengerd_database"
            ).fallbackToDestructiveMigration()
                .build()
            INSTANCE = instance
            return instance
        }

            private var INSTANCE:DataBaseOfUsers?=null

        }
    }
