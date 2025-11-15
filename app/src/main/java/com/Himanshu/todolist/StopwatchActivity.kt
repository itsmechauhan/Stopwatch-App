package com.Himanshu.todolist

import android.animation.ObjectAnimator
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.LinearInterpolator
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.floatingactionbutton.FloatingActionButton

class StopwatchActivity : AppCompatActivity() {

    private lateinit var tvTimer: TextView
    private lateinit var btnStart: FloatingActionButton
    private lateinit var btnPause: FloatingActionButton
    private lateinit var btnReset: FloatingActionButton
    private lateinit var fabBack: FloatingActionButton

    private var isRunning = false
    private var startTime = 0L
    private var elapsedTime = 0L
    private val handler = Handler(Looper.getMainLooper())

    private val updateTimer = object : Runnable {
        override fun run() {
            if (isRunning) {
                val totalTime = elapsedTime + (System.currentTimeMillis() - startTime)
                val minutes = (totalTime / 1000) / 60
                val seconds = (totalTime / 1000) % 60
                val millis = totalTime % 1000
                tvTimer.text = String.format("%02d:%02d:%03d", minutes, seconds, millis)
                handler.postDelayed(this, 10)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_stopwatch)

        tvTimer = findViewById(R.id.tvTimer)
        btnStart = findViewById(R.id.btnStart)
        btnPause = findViewById(R.id.btnPause)
        btnReset = findViewById(R.id.btnReset)
        fabBack = findViewById(R.id.fabBack)

        val timerCircle = findViewById<android.view.View>(R.id.timerCircle)

        btnStart.setOnClickListener {
            if (!isRunning) {
                isRunning = true
                startTime = System.currentTimeMillis()
                handler.post(updateTimer)
                animatePulse(timerCircle)
            }
        }

        btnPause.setOnClickListener {
            if (isRunning) {
                isRunning = false
                elapsedTime += System.currentTimeMillis() - startTime
                handler.removeCallbacks(updateTimer)
            }
        }

        btnReset.setOnClickListener {
            isRunning = false
            elapsedTime = 0L
            handler.removeCallbacks(updateTimer)
            tvTimer.text = "00:00:000"
            timerCircle.scaleX = 1f
            timerCircle.scaleY = 1f
        }

        fabBack.setOnClickListener { finish() }
    }

    private fun animatePulse(view: android.view.View) {
        val scaleUpX = ObjectAnimator.ofFloat(view, "scaleX", 1f, 1.1f)
        val scaleUpY = ObjectAnimator.ofFloat(view, "scaleY", 1f, 1.1f)
        scaleUpX.duration = 600
        scaleUpY.duration = 600
        scaleUpX.repeatCount = ObjectAnimator.INFINITE
        scaleUpY.repeatCount = ObjectAnimator.INFINITE
        scaleUpX.repeatMode = ObjectAnimator.REVERSE
        scaleUpY.repeatMode = ObjectAnimator.REVERSE
        scaleUpX.interpolator = LinearInterpolator()
        scaleUpY.interpolator = LinearInterpolator()
        scaleUpX.start()
        scaleUpY.start()
    }
}
