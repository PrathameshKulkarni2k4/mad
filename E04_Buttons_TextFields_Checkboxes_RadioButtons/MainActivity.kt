package com.example.basicwidgets
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*
 
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
 
        val etName        = findViewById<EditText>(R.id.etName)
        val btnSubmit     = findViewById<Button>(R.id.btnSubmit)
        val chkNewsletter = findViewById<CheckBox>(R.id.chkNewsletter)
        val radioGroup    = findViewById<RadioGroup>(R.id.radioGroup)
        val toggleNotify  = findViewById<ToggleButton>(R.id.toggleNotify)
        val tvResult      = findViewById<TextView>(R.id.tvResult)
 
        btnSubmit.setOnClickListener {
            tvResult.text = "Hello, ${etName.text}!"
        }
        chkNewsletter.setOnCheckedChangeListener { _, isChecked ->
            Toast.makeText(this, if (isChecked) "Subscribed" else "Unsubscribed",
                Toast.LENGTH_SHORT).show()
        }
        radioGroup.setOnCheckedChangeListener { _, id ->
            val rb = findViewById<RadioButton>(id)
            tvResult.text = "Selected: ${rb.text}"
        }
        toggleNotify.setOnCheckedChangeListener { _, isChecked ->
            tvResult.text = if (isChecked) "Notifications ON" else "Notifications OFF"
        }
    }
}
