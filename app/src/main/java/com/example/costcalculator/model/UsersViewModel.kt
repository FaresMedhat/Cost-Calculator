package com.example.costcalculator.model

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.costcalculator.Repository.Repository
import com.example.costcalculator.data.DataBaseOfUsers
import com.example.costcalculator.data.Users
import kotlinx.coroutines.launch

class UsersViewModel(application: Application) : AndroidViewModel(application) {
    val allPassengers :LiveData<List<Users>>
    val allUsersSharedMoney :LiveData<List<Users>>
    private val _sumOfPassengers = MutableLiveData<Int>(0)
    val sumOfPassengers: LiveData<Int> get() = _sumOfPassengers
    private val _totalCost =MutableLiveData<Double>()
    val totalCost:LiveData<Double>get() = _totalCost
    lateinit var repository: Repository
    init {
        val passengersDao = DataBaseOfUsers.getInstance(application).passengrsDao()
        repository=Repository(passengersDao)
        allPassengers = repository.allPassengers
        allUsersSharedMoney = repository.allUsersSharedMoney
    }
    fun insertDBPassengers(passengers: Users){
        viewModelScope.launch {
            repository.insertPassenger(passengers)
        }
    }

    fun updateDBPassengers(passengers: Users){
        viewModelScope.launch {
            repository.updatePassenger(passengers)
        }
    }

    fun deletDBPassengers(passengers: Users){
        viewModelScope.launch {
            repository.deletePassenger(passengers)
        }
    }

    fun calculateRemain(payments :Double ,cost:Double,numberOfPassengers:Int):Double{
        return (payments)- (cost*numberOfPassengers)
    }
    fun calculateTotalCost(cost: Double,numberOfPassengers: Int){
        if(numberOfPassengers>=0){
            _totalCost.value= cost*numberOfPassengers
        }else{
            _totalCost.value =0.0
        }
    }

    fun addPassengers(numberOfPassengers: Int){
        _sumOfPassengers.value += numberOfPassengers

    }
    fun removePassengers(numberOfPassengers: Int){
        if (numberOfPassengers>=0){
            _sumOfPassengers.value-=numberOfPassengers
        }else{
            _sumOfPassengers.value =0
        }

    }

}