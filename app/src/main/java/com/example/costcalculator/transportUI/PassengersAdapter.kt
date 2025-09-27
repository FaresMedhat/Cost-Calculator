package com.example.costcalculator.transportUI

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.costcalculator.R
import com.example.costcalculator.data.Users
import com.example.costcalculator.databinding.FragmentDesignItemBinding
import com.example.costcalculator.model.UsersViewModel

class PassengersAdapter(private val viewModel: UsersViewModel, val costOfTransport:Double):RecyclerView.Adapter<PassengersAdapter.PassengersViewHolder>() {
    var passengersList=ArrayList<Users>()
    class PassengersViewHolder(view: View):RecyclerView.ViewHolder(view){
        val binding = FragmentDesignItemBinding.bind(view)

        fun bindingFromViewHolder(item:Users, costOfTransport: Double, viewModel: UsersViewModel, passengersList : ArrayList<Users>){
            binding.apply {
               txtName.text= item.name
                txtPay.text = item.payment.toString()
                var payment = item.payment.toDouble()
                var numberOfPassengers = item.passengersCount
                txtRemain.text = viewModel.calculateRemain(payment,costOfTransport,numberOfPassengers).toString()
                binding.delet.setOnClickListener {
                    viewModel.deletDBPassengers(item)
                }

            }
        }

    }
    override fun onCreateViewHolder(parent: ViewGroup,viewType: Int): PassengersViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.fragment_design_item,parent,false)
        return PassengersViewHolder(view)


    }

    override fun onBindViewHolder(holder: PassengersViewHolder, position: Int) {
        val passenger =passengersList[position]
        holder.bindingFromViewHolder(passenger,costOfTransport, viewModel ,passengersList)

    }

    override fun getItemCount(): Int {
        return passengersList.size

    }
    fun updateList(list:List<Users>){
        passengersList.clear()
        passengersList.addAll(list)

        notifyDataSetChanged()
    }


}