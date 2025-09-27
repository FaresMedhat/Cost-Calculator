package com.example.costcalculator.sharedMoneyUI

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView.LayoutManager
import com.example.costcalculator.databinding.FragmentSharedMoneyBinding
import com.example.costcalculator.model.UsersViewModel
import com.example.costcalculator.transportUI.PassengersAdapter
import com.example.costcalculator.ui.Add_user_cost


class Shared_money : Fragment() {
    lateinit var binding: FragmentSharedMoneyBinding
    lateinit var viewModel: UsersViewModel
    lateinit var adapter: PassengersAdapter


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentSharedMoneyBinding.inflate(inflater,container,false)

        viewModel=ViewModelProvider(
            requireActivity(),ViewModelProvider.AndroidViewModelFactory.getInstance
                (requireActivity().application)).get(UsersViewModel::class.java)

        binding.btnSaveAmountOfMoney.setOnClickListener {
            if(binding.edAmount.text.isNotEmpty()){
                val amountOfMoney = binding.edAmount.text.toString().toDouble()
                binding.rvUsers.setHasFixedSize(true)
                binding.rvUsers.layoutManager = LinearLayoutManager(requireContext(),LinearLayoutManager.VERTICAL,false)
                adapter = PassengersAdapter(viewModel,amountOfMoney)
                binding.rvUsers.adapter = adapter
            }else{
                Log.d("DEBUG","Amount is empty")
            }
            viewModel.allUsersSharedMoney.observe(viewLifecycleOwner){ list->
                list?.let {
                    adapter.updateList(list)
                }
            }
            }

        binding.btnAddUser.setOnClickListener {
            bottomSheetDialog()
        }

        return binding.root
    }
    fun bottomSheetDialog(){
        val bottomSheetDialog = Add_user_cost()
        bottomSheetDialog.show(parentFragmentManager, "TAG")
    }


}