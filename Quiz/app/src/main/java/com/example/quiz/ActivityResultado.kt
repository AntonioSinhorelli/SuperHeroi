package com.example.quiz

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ActivityResultado : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resultado)

        val b = intent.getIntExtra("B", 0)
        val s = intent.getIntExtra("S", 0)
        val c = intent.getIntExtra("C", 0)

        val tv = findViewById<TextView>(R.id.tvRes)

        if (b >= s && b >= c) {
            tv.text = "Seu herói é o Batman! 🦇"
        } else if (s >= b && s >= c) {
            tv.text = "Seu herói é o Homem-Aranha! 🕷️"
        } else {
            tv.text = "Seu herói é o Capitão América! 🛡️"
        }
    }
}
