package com.example.costcalculator.ui

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import com.example.costcalculator.data.Users
import com.example.costcalculator.databinding.FragmentAddUserCostBinding
import com.example.costcalculator.model.UsersViewModel
import com.google.android.material.bottomsheet.BottomSheetDialogFragment


class Add_user_cost : BottomSheetDialogFragment() {
    lateinit var binding:FragmentAddUserCostBinding
    lateinit var viewModelOfPassengers:UsersViewModel


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    @SuppressLint("SuspiciousIndentation")
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding=FragmentAddUserCostBinding.inflate(inflater,container,false)

        viewModelOfPassengers = ViewModelProvider(requireActivity(),ViewModelProvider
            .AndroidViewModelFactory.getInstance(requireActivity().application))
            .get(UsersViewModel::class.java)
        Log.d("DEBUG","Problem in viewModel intialzation")

        binding.btnSave.setOnClickListener {

            val name = binding.edName.text.toString()
            val payment:Double? = binding.edPayment.text.toString().toDoubleOrNull()
            val remain = 0.0
            var passengersCount = binding.edNumberOfuser.text.toString().toIntOrNull()?:1
                if (payment != null) {
                    if (name.isNotEmpty()&&payment>=0){
                        val passenger = Users(0,name = name,payment=payment,remain=remain,passengersCount)
                        viewModelOfPassengers.insertDBPassengers(passenger)
                        binding.edName.text.clear()
                        binding.edPayment.text.clear()
                        binding.edNumberOfuser.text.clear()

                    }else{
                        Log.d("DEBUG", "Name is empty or payment is invalid")
                    }
                }else{
                    Log.d("DEBUG", "Payment is not a number")
                }


            viewModelOfPassengers.addPassengers(passengersCount)
        }


        return binding.root
    }



    }
