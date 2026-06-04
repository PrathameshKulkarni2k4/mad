package com.example.layoutsdemo;
 
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.GridView;
import android.widget.ListView;
import android.widget.Toast;
import android.view.View;
 
public class MainActivity extends AppCompatActivity {
 
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
 
        // ── ListView Setup ─────────────────────────────────
        // Data to display in the list
        String[] fruits = {"Apple", "Banana", "Cherry",
                           "Dates", "Elderberry", "Fig"};
 
        // ArrayAdapter bridges the String[] data to the ListView UI
        ArrayAdapter<String> listAdapter = new ArrayAdapter<>(
            this,                                // context
            android.R.layout.simple_list_item_1, // built-in single-line layout
            fruits                               // data array
        );
 
        ListView listView = findViewById(R.id.listView);
        listView.setAdapter(listAdapter);
 
        // Handle item tap in ListView
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View v,
                                    int position, long id) {
                Toast.makeText(MainActivity.this,
                    "You selected: " + fruits[position],
                    Toast.LENGTH_SHORT).show();
            }
        });
 
        // ── GridView Setup ─────────────────────────────────
        String[] colors = {"Red", "Green", "Blue", "Yellow",
                           "Purple", "Orange", "Pink", "Cyan"};
 
        ArrayAdapter<String> gridAdapter = new ArrayAdapter<>(
            this,
            android.R.layout.simple_list_item_1,
            colors
        );
 
        GridView gridView = findViewById(R.id.gridView);
        gridView.setAdapter(gridAdapter);
 
        gridView.setOnItemClickListener((parent, v, position, id) ->
            Toast.makeText(this, "Grid item: " + colors[position],
                Toast.LENGTH_SHORT).show()
        );
    }
}
