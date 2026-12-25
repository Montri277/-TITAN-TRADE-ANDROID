package com.titan.trade

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.rgb(12, 18, 30)
        window.navigationBarColor = Color.rgb(12, 18, 30)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(24, 30, 24, 24)
        layout.setBackgroundColor(Color.rgb(12, 18, 30))

        fun addText(text: String, size: Float, color: Int) {
            val view = TextView(this)
            view.text = text
            view.textSize = size
            view.setTextColor(color)
            view.setPadding(0, 12, 0, 12)
            layout.addView(view)
        }

        addText("TITAN TRADE", 30f, Color.WHITE)
        addText("ANDROID TRADING BOT", 13f, Color.LTGRAY)

        addText("TOTAL BALANCE", 14f, Color.LTGRAY)
        addText("$100.00", 34f, Color.WHITE)

        addText("MARKET WATCH", 20f, Color.WHITE)
        addText("BTC / USDT     Loading...", 17f, Color.WHITE)
        addText("ETH / USDT     Loading...", 17f, Color.WHITE)
        addText("BNB / USDT     Loading...", 17f, Color.WHITE)

        addText("BOT STATUS", 20f, Color.WHITE)
        addText("PAPER TRADING MODE", 16f, Color.GREEN)

        val button = Button(this)
        button.text = "START BOT"
        layout.addView(button)

        button.setOnClickListener {
            Toast.makeText(
                this,
                "Demo mode - no real trades",
                Toast.LENGTH_LONG
            ).show()
        }

        addText("Profit / Loss: --", 18f, Color.WHITE)

        setContentView(layout)
    }
}
