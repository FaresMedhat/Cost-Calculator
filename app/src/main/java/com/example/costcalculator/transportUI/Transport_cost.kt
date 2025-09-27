package com.example.costcalculator.transportUI

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.costcalculator.databinding.FragmentTransportCostBinding
import com.example.costcalculator.model.UsersViewModel
import com.example.costcalculator.ui.Add_user_cost


class Transport_cost() :Fragment() {
    lateinit var binding: FragmentTransportCostBinding
    lateinit var rvMainPassenger: RecyclerView
    lateinit var viewModel: UsersViewModel
    lateinit var adapter: PassengersAdapter


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentTransportCostBinding.inflate(inflater, container, false)
        return binding.root


    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.btnAddUser.setOnClickListener {
            bottomSheetDialog()
        }
        viewModel = ViewModelProvider(
            requireActivity(),
            ViewModelProvider.AndroidViewModelFactory
                .getInstance(requireActivity().application)
        ).get(UsersViewModel::class.java)

         binding.btnSaveCost.setOnClickListener {
             if (binding.edCost.text.isNotEmpty()) {
                 val costOfTransport: Double = binding.edCost.text.toString().toDouble()

                 binding.rvTransportCos.setHasFixedSize(true)
                 binding.rvTransportCos.layoutManager =
                     LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)
                 adapter = PassengersAdapter(viewModel,costOfTransport)
                 binding.rvTransportCos.adapter = adapter


                 viewModel.allPassengers.observe(viewLifecycleOwner) { list ->
                     list?.let {
                         adapter.updateList(list)

                     }

                 }
                 viewModel.sumOfPassengers.observe(viewLifecycleOwner){
                         sum-> binding.numberOfPassengers.text=sum.toString()
                     viewModel.calculateTotalCost(costOfTransport,sum)
                 }

                 viewModel.totalCost.observe(viewLifecycleOwner){
                         total->binding.txtTotalCostOfTransport.text = total.toString()
                 }

             }else{
                 Log.d("DEBUG","Cost is empty")
             }
         }
        }
    fun bottomSheetDialog() {
        val bottomSheetDialog = Add_user_cost()
        bottomSheetDialog.show(parentFragmentManager, "TAG")

    }


    }







