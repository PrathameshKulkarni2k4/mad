package com.example.myfirstapp
 
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
 
class MainActivity : AppCompatActivity() {
 
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
 
        val tvHello  = findViewById<TextView>(R.id.tvHello)
        val btnClick = findViewById<Button>(R.id.btnClick)
 
        btnClick.setOnClickListener {
            tvHello.text = "You clicked the button!"
            Toast.makeText(this, "Hello from Android!", Toast.LENGTH_SHORT).show()
        }
    }
}
