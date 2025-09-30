package com.example.customlivedata.customlivedata

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.customlivedata.customlivedata.MainViewModel
import com.example.customlivedata.databinding.ActivityMainBinding
import com.example.customlivedata.wrapper.WrapperLiveDataTestActivity

class MainActivity : AppCompatActivity() {
    private lateinit var mainViewModel: MainViewModel
    private var _binding: ActivityMainBinding? = null

    private val binding: ActivityMainBinding
            get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        mainViewModel = ViewModelProvider(this)[MainViewModel::class.java]

        mainViewModel.myCounterValue.addObserver(this) { counterValue->
            counterValue?.run {
                binding.tvCounter.text = this.toString()
            }
        }

        binding.btnStartCounter.setOnClickListener {
            mainViewModel.runCounter()
        }

        binding.btnNextActivity.setOnClickListener {
            startActivity(Intent(this@MainActivity, WrapperLiveDataTestActivity::class.java))
        }
    }
}