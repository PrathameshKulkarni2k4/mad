package com.example.layoutsdemo
 
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*
 
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
 
        val fruits = arrayOf("Apple","Banana","Cherry","Dates","Fig")
        val listAdapter = ArrayAdapter(this,
            android.R.layout.simple_list_item_1, fruits)
        val listView = findViewById<ListView>(R.id.listView)
        listView.adapter = listAdapter
        listView.setOnItemClickListener { _, _, pos, _ ->
            Toast.makeText(this, "Selected: ${fruits[pos]}",
                Toast.LENGTH_SHORT).show()
        }
 
        val colors = arrayOf("Red","Green","Blue","Yellow","Purple")
        val gridView = findViewById<GridView>(R.id.gridView)
        gridView.adapter = ArrayAdapter(this,
            android.R.layout.simple_list_item_1, colors)
        gridView.setOnItemClickListener { _, _, pos, _ ->
            Toast.makeText(this, "Grid: ${colors[pos]}",
                Toast.LENGTH_SHORT).show()
        }
    }
}
