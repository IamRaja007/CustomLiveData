package com.example.customlivedata.wrapper

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.customlivedata.databinding.ActivityWrapperTestBinding

class WrapperLiveDataTestActivity : AppCompatActivity() {

    private var _binding: ActivityWrapperTestBinding? = null

    private val binding:ActivityWrapperTestBinding
        get() = _binding!!

    private var timerLiveData: CountdownTimerLiveData? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityWrapperTestBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnStartCounter.setOnClickListener {
            runTimer()
        }
    }

    private fun runTimer() {
        timerLiveData?.stop()

        timerLiveData = CountdownTimerLiveData(10_000)

        timerLiveData?.observe(this) {
            binding.tvCounter.text = "$it"
        }
    }
}