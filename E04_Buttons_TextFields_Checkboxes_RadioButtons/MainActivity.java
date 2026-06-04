package com.example.basicwidgets;
 
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;
 
public class MainActivity extends AppCompatActivity {
 
    // Declare all widget variables at class level
    EditText etName;
    Button btnSubmit;
    CheckBox chkNewsletter;
    RadioGroup radioGroup;
    ToggleButton toggleNotify;
    TextView tvResult;
 
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
 
        // ── Connect XML views to Java variables ──────────
        etName        = findViewById(R.id.etName);
        btnSubmit     = findViewById(R.id.btnSubmit);
        chkNewsletter = findViewById(R.id.chkNewsletter);
        radioGroup    = findViewById(R.id.radioGroup);
        toggleNotify  = findViewById(R.id.toggleNotify);
        tvResult      = findViewById(R.id.tvResult);
 
        // ── Button Click ─────────────────────────────────
        btnSubmit.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            if (name.isEmpty()) {
                Toast.makeText(this, "Please enter your name",
                    Toast.LENGTH_SHORT).show();
            } else {
                tvResult.setText("Hello, " + name + "!");
            }
        });
 
        // ── CheckBox State Change ────────────────────────
        chkNewsletter.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                Toast.makeText(this, "Subscribed to newsletter",
                    Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Unsubscribed",
                    Toast.LENGTH_SHORT).show();
            }
        });
 
        // ── RadioGroup Selection ─────────────────────────
        radioGroup.setOnCheckedChangeListener((group, checkedId) -> {
            RadioButton selected = findViewById(checkedId);
            tvResult.setText("Gender selected: " + selected.getText());
        });
 
        // ── ToggleButton State Change ────────────────────
        toggleNotify.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                tvResult.setText("Notifications: ON");
            } else {
                tvResult.setText("Notifications: OFF");
            }
        });
    }
}
