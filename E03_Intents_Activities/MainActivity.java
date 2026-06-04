package com.example.intentdemo;
 
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
 
public class MainActivity extends AppCompatActivity {
 
    EditText etMessage;
    Button btnExplicit, btnImplicit;
 
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
 
        etMessage   = findViewById(R.id.etMessage);
        btnExplicit = findViewById(R.id.btnExplicit);
        btnImplicit = findViewById(R.id.btnImplicit);
 
        // ── EXPLICIT INTENT ────────────────────────────────
        // We directly name the class we want to open
        btnExplicit.setOnClickListener(v -> {
            String message = etMessage.getText().toString();
 
            // Create intent pointing to SecondActivity
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
 
            // Attach the message with a KEY so SecondActivity can find it
            intent.putExtra("MESSAGE_KEY", message);
 
            // Launch SecondActivity
            startActivity(intent);
        });
 
        // ── IMPLICIT INTENT ────────────────────────────────
        // We don't name a class — Android finds the browser itself
        btnImplicit.setOnClickListener(v -> {
            Intent browserIntent = new Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://www.google.com")
            );
            startActivity(browserIntent);
        });
    }
}
