package com.example.icetask3

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity




class MainActivity : AppCompatActivity() {

    @SuppressLint("WrongViewCast")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val tempOutput = findViewById<TextView>(R.id.txtOutput)
        val btnArray = findViewById<ImageButton>(R.id.btnArray)

        btnArray.setOnClickListener {

            val temp = arrayOf(25, 30, 22, 28, 26)

            var total = 0

            for (value in temp) {
                total += value
            }

            val average = total.toDouble() / temp.size

            tempOutput.text = "Total: $total \nAverage: $average"
        }
    }
}
