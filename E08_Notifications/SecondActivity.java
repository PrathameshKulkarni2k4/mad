package com.example.notificationdemo;
 
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Toast;
 
public class SecondActivity extends AppCompatActivity {
 
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);
 
        Toast.makeText(this,
            "Opened from Notification!",
            Toast.LENGTH_LONG).show();
    }
}
