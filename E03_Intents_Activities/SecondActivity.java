package com.example.intentdemo;
 
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
 
public class SecondActivity extends AppCompatActivity {
 
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);
 
        TextView tvMessage = findViewById(R.id.tvMessage);
        Button btnBack     = findViewById(R.id.btnBack);
 
        // Retrieve the Intent that started this Activity
        Intent receivedIntent = getIntent();
 
        // Get the value using the same KEY used in MainActivity
        String message = receivedIntent.getStringExtra("MESSAGE_KEY");
 
        // Show the message in the TextView
        if (message != null && !message.isEmpty()) {
            tvMessage.setText(message);
        } else {
            tvMessage.setText("(no message sent)");
        }
 
        // Go back button — closes this Activity
        btnBack.setOnClickListener(v -> finish());
    }
}
