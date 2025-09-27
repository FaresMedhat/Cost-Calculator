package com.example.costcalculator.ui

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.costcalculator.R
import com.example.costcalculator.databinding.ActivityMainBinding
import com.example.costcalculator.sharedMoneyUI.Shared_money
import com.example.costcalculator.transportUI.Transport_cost

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        if (savedInstanceState==null){
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, Home_Fragment())
                .addToBackStack(null).commit()
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun navigationCost(view :View){
       supportFragmentManager.beginTransaction().
       replace(R.id.fragment_container, Transport_cost())
           .addToBackStack(null).commit()

    }
    fun navigationSharedMoney(view :View){
        supportFragmentManager.beginTransaction().
        replace(R.id.fragment_container, Shared_money())
            .addToBackStack(null).commit()

    }
}