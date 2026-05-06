package com.example.quiz

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.RadioGroup
import androidx.appcompat.app.AppCompatActivity

class Activity3 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main3)

        var b = intent.getIntExtra("B", 0)
        var s = intent.getIntExtra("S", 0)
        var c = intent.getIntExtra("C", 0)

        findViewById<Button>(R.id.btn3).setOnClickListener {
            val rg = findViewById<RadioGroup>(R.id.rg3)
            when (rg.checkedRadioButtonId) {
                R.id.optB3 -> b++
                R.id.optS3 -> s++
                R.id.optC3 -> c++
            }
            val intent = Intent(this, ActivityResultado::class.java)
            intent.putExtra("B", b)
            intent.putExtra("S", s)
            intent.putExtra("C", c)
            startActivity(intent)
        }
    }
}