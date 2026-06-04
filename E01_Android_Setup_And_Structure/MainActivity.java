package com.example.myfirstapp;
 
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
 
public class MainActivity extends AppCompatActivity {
 
    // Step 1: Declare your UI variables at the top of the class
    TextView tvHello;
    Button btnClick;
 
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Step 2: Link this Java file to the XML layout
        setContentView(R.layout.activity_main);
 
        // Step 3: Connect XML views to Java variables using their IDs
        tvHello  = findViewById(R.id.tvHello);
        btnClick = findViewById(R.id.btnClick);
 
        // Step 4: Set a click listener on the button
        btnClick.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tvHello.setText("You clicked the button!");
                Toast.makeText(MainActivity.this,
                    "Hello from Android!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
