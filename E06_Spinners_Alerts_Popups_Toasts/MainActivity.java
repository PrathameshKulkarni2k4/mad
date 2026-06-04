package com.example.widgetsdemo;
 
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;
 
public class MainActivity extends AppCompatActivity {
 
    Spinner spinner;
    TextView tvSelected;
    Button btnAlert, btnPopup, btnToast;
 
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
 
        spinner     = findViewById(R.id.spinner);
        tvSelected  = findViewById(R.id.tvSelected);
        btnAlert    = findViewById(R.id.btnAlert);
        btnPopup    = findViewById(R.id.btnPopup);
        btnToast    = findViewById(R.id.btnToast);
 
        // ── Spinner Setup ─────────────────────────────────
        // Create adapter from the string-array in strings.xml
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
            this,                                        // Context
            R.array.planets_array,                       // the array resource
            android.R.layout.simple_spinner_item         // how each item looks
        );
        // Set how the dropdown list items look
        adapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
 
        // Listen for spinner selections
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, android.view.View v,
                                       int position, long id) {
                String selected = parent.getItemAtPosition(position).toString();
                tvSelected.setText("Selected: " + selected);
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                tvSelected.setText("Nothing selected");
            }
        });
 
        // ── Alert Dialog ──────────────────────────────────
        btnAlert.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                .setTitle("Confirm Action")
                .setMessage("Are you sure you want to proceed?")
                .setPositiveButton("Yes", (dialog, which) -> {
                    Toast.makeText(this, "You clicked YES",
                        Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("No", (dialog, which) -> {
                    Toast.makeText(this, "You clicked NO",
                        Toast.LENGTH_SHORT).show();
                })
                .setCancelable(false) // User MUST tap Yes or No
                .create()
                .show();
        });
 
        // ── Popup Dialog ──────────────────────────────────
        btnPopup.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                .setTitle("Pop Up!")
                .setMessage("This is a simple popup message.")
                .setPositiveButton("OK", null) // null = just close it
                .create()
                .show();
        });
 
        // ── Toast ─────────────────────────────────────────
        btnToast.setOnClickListener(v -> {
            Toast toast = Toast.makeText(
                this,
                "Hello! This is a Toast message!",
                Toast.LENGTH_SHORT
            );
            // Optional: change toast position
            // toast.setGravity(Gravity.TOP | Gravity.CENTER_HORIZONTAL, 0, 100);
            toast.show();
        });
    }
}
