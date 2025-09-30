package com.example.customlivedata.wrapper

import android.os.CountDownTimer
import androidx.lifecycle.LiveData

/**
 * CountdownTimerLiveData is a lifecycle-aware LiveData wrapper around Android's CountDownTimer.
 *
 * It emits countdown values in seconds, starting from [duration] down to 0, updating every [interval] milliseconds.
 *
 * Key behavior:
 * - When this LiveData becomes active (has at least one active observer), it starts the countdown automatically.
 * - The initial value (starting time in seconds) is emitted immediately to ensure the observer sees the correct start value.
 * - On every tick, it updates its value with the remaining time (in seconds), which triggers observer callbacks.
 * - When the countdown finishes, it emits 0.
 * - When the LiveData becomes inactive (no active observers), the timer is automatically canceled to avoid unnecessary resource usage.
 *
 * Additional Notes:
 * - The `stop()` function allows manual cancellation of the timer if needed (e.g., when restarting or stopping early).
 * - Using LiveData ensures lifecycle-awareness: UI components observe safely without worrying about memory leaks or manual cleanup.
 * - Integer division is used to convert milliseconds to seconds. If precise rounding is required, consider rounding up to avoid skipping seconds.
 *
 * Example usage:
 * You can see in [WrapperLiveDataTestActivity]
 */

class CountdownTimerLiveData(
    private val duration: Long,
    private val interval: Long = 1000L
) : LiveData<Long>() {

    private var timer: CountDownTimer? = null

    override fun onActive() {
        super.onActive()
        // emit initial value immediately
        value = duration / 1000

        timer = object : CountDownTimer(duration, interval) {
            override fun onTick(millisUntilFinished: Long) {
                value = millisUntilFinished / 1000
            }

            override fun onFinish() {
                value = 0
            }
        }.start()
    }

    override fun onInactive() {
        super.onInactive()
        stop()
    }

    fun stop() {
        timer?.cancel()
    }
}
