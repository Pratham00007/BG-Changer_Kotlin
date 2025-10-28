package com.example.app5

import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val buttonHot = findViewById<Button>(R.id.butHot)
        val buttonCool = findViewById<Button>(R.id.butCool)
        val linearLayout = findViewById<LinearLayout>(R.id.LinearLayout)

        buttonHot.setOnClickListener {
//            set bg of app to Red
            linearLayout.setBackgroundColor(getColor(android.R.color.holo_red_light))
        }
        buttonCool.setOnClickListener {
//            set bg of app to Blue
            linearLayout.setBackgroundColor(getColor(android.R.color.holo_blue_light))}


    }
}