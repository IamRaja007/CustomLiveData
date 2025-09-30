package com.example.customlivedata.customlivedata

import android.os.Handler
import android.os.Looper
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner

typealias MyObserver<T> = (T?) -> Unit

open class MyLiveData<T> {

    private var dataHolder: T? = null
    private val observers = HashMap<MyObserverWrapper, LifeCycleObserverWrapper>()
    private val mainHandler = Handler(Looper.getMainLooper())

    //Synchronous setValue
    protected open fun setValue(value: T) {
        dataHolder = value
        notifyObservers()
    }

    //Asynchronous postValue
    protected open fun postValue(value: T) {
        mainHandler.post { setValue(value) }
    }

    fun getValue(): T? = dataHolder

    fun addObserver(lifecycleOwner: LifecycleOwner, observer: MyObserver<T>) {
        val wrapperAroundObserver = MyObserverWrapper(observer)
        val lifecycleObserverWrapper = LifeCycleObserverWrapper(lifecycleOwner, wrapperAroundObserver)
        lifecycleOwner.lifecycle.addObserver(lifecycleObserverWrapper)
        observers[wrapperAroundObserver] = lifecycleObserverWrapper

        // Notify immediately if lifecycle is at least started
        if (lifecycleOwner.lifecycle.currentState.isAtLeast(Lifecycle.State.STARTED)) {
            wrapperAroundObserver.notify(dataHolder)
        }
    }

    fun removeObserver(observer: MyObserver<T>) {
        val wrapperAssociatedWithTheGivenObserver = observers.keys.find { it.observer === observer }
        wrapperAssociatedWithTheGivenObserver?.let {

            observers[it]?.let { lifeCycleObserver ->
                lifeCycleObserver.lifecycleOwner.lifecycle.removeObserver(lifeCycleObserver)
            }

            observers.remove(it) //removing from the map we have in this class
        }
    }

    private fun notifyObservers() {
        observers.keys.forEach { wrapperAroundObserver ->
            val lifecycle = observers[wrapperAroundObserver]?.lifecycleOwner?.lifecycle
            if (lifecycle != null && lifecycle.currentState.isAtLeast(Lifecycle.State.STARTED)) {
                wrapperAroundObserver.notify(dataHolder)
            }
        }
    }

    //Wrapper around MyObserver, helps keep things clean and focused, it can be used to store other logic
    private inner class MyObserverWrapper(val observer: MyObserver<T>) {
        fun notify(value: T?) {
            observer(value)
        }
    }

    private inner class LifeCycleObserverWrapper(
        val lifecycleOwner: LifecycleOwner,
        private val observerWrapper: MyObserverWrapper
    ) : DefaultLifecycleObserver {

        override fun onStart(owner: LifecycleOwner) {
            observerWrapper.notify(dataHolder)
        }

        override fun onDestroy(owner: LifecycleOwner) {
            removeObserver(observerWrapper.observer)
        }
    }
}