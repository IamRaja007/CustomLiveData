package com.example.customlivedata.customlivedata

//just make setValue and postValue public.. so that the data becomes mutable for this class
class MyMutableLiveData<T> : MyLiveData<T>() {
    public override fun setValue(value: T) {
        super.setValue(value)
    }

    public override fun postValue(value: T) {
        super.postValue(value)
    }
}