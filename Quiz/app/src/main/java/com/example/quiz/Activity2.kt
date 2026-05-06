package com.example.quiz

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.RadioGroup
import androidx.appcompat.app.AppCompatActivity

class Activity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)

        var b = intent.getIntExtra("B", 0)
        var s = intent.getIntExtra("S", 0)
        var c = intent.getIntExtra("C", 0)

        findViewById<Button>(R.id.btn2).setOnClickListener {
            val rg = findViewById<RadioGroup>(R.id.rg2)
            when (rg.checkedRadioButtonId) {
                R.id.optB2 -> b++
                R.id.optS2 -> s++
                R.id.optC2 -> c++
            }
            val intent = Intent(this, Activity3::class.java)
            intent.putExtra("B", b)
            intent.putExtra("S", s)
            intent.putExtra("C", c)
            startActivity(intent)
        }
    }
}