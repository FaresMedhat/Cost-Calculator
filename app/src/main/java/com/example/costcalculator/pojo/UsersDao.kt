package com.example.costcalculator.pojo

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.costcalculator.data.Users
@Dao
interface UsersDao {
    @Insert
     suspend fun insert (passengers: Users)
    @Update
    suspend fun update (passengers: Users)
    @Delete
   suspend fun delete (passengers: Users)
    @Query("SELECT * FROM passengers")
    fun getAllUsers():LiveData<List<Users>>
}