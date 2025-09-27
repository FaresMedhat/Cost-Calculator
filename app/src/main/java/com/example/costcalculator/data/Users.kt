package com.example.costcalculator.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity (tableName = "passengers")
data class Users(
   @PrimaryKey (autoGenerate = true) val id:Int = 0,
    val name:String,
    val payment:Double,
    val remain:Double,
    val passengersCount :Int
)
