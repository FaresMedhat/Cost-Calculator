package com.example.costcalculator.Repository

import androidx.lifecycle.LiveData
import com.example.costcalculator.data.Users
import com.example.costcalculator.pojo.UsersDao

class Repository(private val dao: UsersDao) {
    val allPassengers:LiveData<List<Users>> = dao.getAllUsers()
    val allUsersSharedMoney:LiveData<List<Users>> =dao.getAllUsers()

    suspend fun insertPassenger(passangers:Users){
        dao.insert(passangers)
    }

    suspend fun updatePassenger(passangers:Users){
        dao.update(passangers)
    }

    suspend fun deletePassenger(passangers:Users){
        dao.delete(passangers)
    }
}