package com.cryptominex.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private val green = Color.rgb(0, 255, 140)
    private val blue = Color.rgb(0, 170, 255)
    private val background = Color.rgb(12, 15, 22)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(24, 30, 24, 30)
            setBackgroundColor(background)
        }

        fun addText(
            text: String,
            size: Float,
            color: Int
        ) {
            val view = TextView(this).apply {
                this.text = text
                textSize = size
                setTextColor(color)
                gravity = Gravity.CENTER
                setPadding(8, 12, 8, 12)
            }
            layout.addView(view)
        }

        addText("CRYPTOMINE X", 30f, green)
        addText("MONERO MINING DASHBOARD", 14f, blue)

        addText("MINING STATUS", 16f, green)
        addText("Engine not connected", 20f, Color.WHITE)

        addText("HASHRATE", 16f, blue)
        addText("0 H/s", 28f, Color.WHITE)

        addText("CPU USAGE", 16f, green)
        addText("Not available", 20f, Color.WHITE)

        addText("WALLET", 16f, blue)
        addText("Not configured", 16f, Color.WHITE)

        val start = Button(this).apply {
            text = "START MINING"
            setTextColor(Color.BLACK)
            setBackgroundColor(green)
            setOnClickListener {
                Toast.makeText(
                    this@MainActivity,
                    "Mining engine is not connected yet.",
                    Toast.LENGTH_LONG
                ).show()
            }
        }

        layout.addView(start)

        val stop = Button(this).apply {
            text = "STOP MINING"
            setTextColor(Color.WHITE)
            setBackgroundColor(Color.DKGRAY)
            isEnabled = false
        }

        layout.addView(stop)

        addText(
            "Mining will only start with your permission.",
            12f,
            blue
        )

        setContentView(layout)
    }
}
