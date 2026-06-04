package com.example.smstelephony;
 
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
 
public class MainActivity extends AppCompatActivity {
 
    EditText etPhone, etSmsMessage;
    Button btnCall, btnSms;
 
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
 
        etPhone     = findViewById(R.id.etPhone);
        etSmsMessage = findViewById(R.id.etSmsMessage);
        btnCall     = findViewById(R.id.btnCall);
        btnSms      = findViewById(R.id.btnSms);
 
        // ── DIAL INTENT ───────────────────────────────────
        // ACTION_DIAL: opens the dialer with number pre-filled
        // User still has to press the call button — no permission needed
        btnCall.setOnClickListener(v -> {
            String number = etPhone.getText().toString().trim();
            if (number.isEmpty()) {
                Toast.makeText(this, "Enter a phone number first",
                    Toast.LENGTH_SHORT).show();
                return;
            }
            Intent dialIntent = new Intent(Intent.ACTION_DIAL);
            dialIntent.setData(Uri.parse("tel:" + number));
            startActivity(dialIntent);
        });
 
        // ── SMS INTENT ────────────────────────────────────
        // ACTION_SENDTO + smsto: URI opens the SMS app
        // sms_body extra pre-fills the message — no permission needed
        btnSms.setOnClickListener(v -> {
            String number  = etPhone.getText().toString().trim();
            String message = etSmsMessage.getText().toString().trim();
            if (number.isEmpty()) {
                Toast.makeText(this, "Enter a phone number first",
                    Toast.LENGTH_SHORT).show();
                return;
            }
            Intent smsIntent = new Intent(Intent.ACTION_SENDTO);
            smsIntent.setData(Uri.parse("smsto:" + number));
            smsIntent.putExtra("sms_body", message);
            startActivity(smsIntent);
        });
    }
}
