package com.example.livedata

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.livedata.databinding.ActivitySecondBinding

class SecondActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySecondBinding
    private val countNumberviewModel: SecondViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)

        countNumberviewModel.number.observe(this) {
            binding.tvNumber.text = it.toString()
        }

        binding.btnCount.setOnClickListener {
            countNumberviewModel.incrementNumber()
        }

    }
}