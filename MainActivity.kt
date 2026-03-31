package com.example.pm25_week3
import com.example.pm25_week3.R
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etName = findViewById<EditText>(R.id.etName)
        val btnHello = findViewById<Button>(R.id.btnHello)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        btnHello.setOnClickListener {
            val name = etName.text.toString()

            if (name.isNotEmpty()) {
                tvResult.text = "Hello, $name 👋"
            } else {
                tvResult.text = "Please enter your name"
            }
        }
    }
}