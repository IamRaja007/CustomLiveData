package com.example.customlivedata.customlivedata

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.customlivedata.customlivedata.MyMutableLiveData
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainViewModel: ViewModel() {
    private var counter : Int = 0

    private val _myCounterValue : MyMutableLiveData<Int> = MyMutableLiveData()
    val myCounterValue : MyLiveData<Int> = _myCounterValue

    fun runCounter(){
        viewModelScope.launch {
            while (counter < 5){
                counter+=1
                _myCounterValue.postValue(counter)
                delay(1000)
            }
        }
    }
}