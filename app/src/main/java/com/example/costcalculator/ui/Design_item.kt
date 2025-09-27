package com.example.costcalculator.ui

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.costcalculator.R
import com.example.costcalculator.databinding.FragmentDesignItemBinding


class Design_item : Fragment() {
    lateinit var binding: FragmentDesignItemBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
       binding=FragmentDesignItemBinding.inflate(inflater,container,false)
        return binding.root
    }


    }
