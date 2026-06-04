package com.example.notificationdemo;
 
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import android.Manifest;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
 
public class MainActivity extends AppCompatActivity {
 
    // Channel ID — can be any unique string
    private static final String CHANNEL_ID  = "demo_channel";
    private static final int    NOTIF_ID    = 101;
    private static final int    PERMISSION_CODE = 200;
 
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
 
        // Step 1: Create the notification channel (needed for API 26+)
        createNotificationChannel();
 
        Button btnNotify = findViewById(R.id.btnNotify);
        btnNotify.setOnClickListener(v -> {
 
            // Step 2: Request POST_NOTIFICATIONS permission on API 33+
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                if (checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)
                        != PackageManager.PERMISSION_GRANTED) {
                    requestPermissions(
                        new String[]{Manifest.permission.POST_NOTIFICATIONS},
                        PERMISSION_CODE);
                    return;
                }
            }
            showNotification();
        });
    }
 
    private void showNotification() {
        // Step 3: Create an Intent to open SecondActivity when tapped
        Intent intent = new Intent(this, SecondActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK |
                        Intent.FLAG_ACTIVITY_CLEAR_TASK);
 
        // Step 4: Wrap it in a PendingIntent
        PendingIntent pendingIntent = PendingIntent.getActivity(
            this, 0, intent, PendingIntent.FLAG_IMMUTABLE);
 
        // Step 5: Build the notification
        NotificationCompat.Builder builder =
            new NotificationCompat.Builder(this, CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_launcher_foreground) // required icon
                .setContentTitle("Hello from Notification!")
                .setContentText("Tap to open Second Activity")
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setContentIntent(pendingIntent) // what happens on tap
                .setAutoCancel(true);             // dismiss on tap
 
        // Step 6: Post the notification
        NotificationManagerCompat manager = NotificationManagerCompat.from(this);
        manager.notify(NOTIF_ID, builder.build());
    }
 
    private void createNotificationChannel() {
        // Only needed for API 26+
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            CharSequence name        = "Demo Channel";
            String description       = "Channel for notification demo";
            int importance           = NotificationManager.IMPORTANCE_DEFAULT;
 
            NotificationChannel channel =
                new NotificationChannel(CHANNEL_ID, name, importance);
            channel.setDescription(description);
 
            // Register the channel with the system
            NotificationManager nm = getSystemService(NotificationManager.class);
            nm.createNotificationChannel(channel);
        }
    }
 
    @Override
    public void onRequestPermissionsResult(int requestCode,
            String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == PERMISSION_CODE) {
            if (grantResults.length > 0 &&
                grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                showNotification();
            } else {
                Toast.makeText(this, "Permission denied — cannot show notification",
                    Toast.LENGTH_SHORT).show();
            }
        }
    }
}
