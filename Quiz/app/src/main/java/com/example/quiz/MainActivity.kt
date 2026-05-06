package com.example.quiz

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.RadioGroup
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btn = findViewById<Button>(R.id.btn1)
        val rg = findViewById<RadioGroup>(R.id.rg1)

        btn.setOnClickListener {
            var b = 0; var s = 0; var c = 0
            when (rg.checkedRadioButtonId) {
                R.id.optB1 -> b++
                R.id.optS1 -> s++
                R.id.optC1 -> c++
            }
            val intent = Intent(this, Activity2::class.java)
            intent.putExtra("B", b)
            intent.putExtra("S", s)
            intent.putExtra("C", c)
            startActivity(intent)
        }
    }
}