package com.example.travelassist.notifications;

import android.Manifest;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;

import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;

import com.example.travelassist.R;

public class ReminderReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {

        String note = intent.getStringExtra("note");

        if (note == null || note.isEmpty()) {
            note = "You have a trip today!";
        }

        // ⭐ Create Notification Channel (Android 8+)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

            NotificationChannel channel = new NotificationChannel(
                    "trip_channel",
                    "Trip Reminder",
                    NotificationManager.IMPORTANCE_HIGH
            );

            NotificationManager manager =
                    context.getSystemService(NotificationManager.class);

            manager.createNotificationChannel(channel);
        }

        // ⭐ Build Notification
        NotificationCompat.Builder builder =
                new NotificationCompat.Builder(context, "trip_channel")
                        .setSmallIcon(R.drawable.ic_launcher_foreground)
                        .setContentTitle("Trip Reminder ✈")
                        .setContentText("Note: " + note)
                        .setPriority(NotificationCompat.PRIORITY_HIGH)
                        .setAutoCancel(true);

        // ⭐ ⭐ ⭐ ANDROID 13 PERMISSION CHECK ⭐ ⭐ ⭐
        if (Build.VERSION.SDK_INT >= 33) {
            if (ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.POST_NOTIFICATIONS
            ) != PackageManager.PERMISSION_GRANTED) {
                return; // Stop if permission not granted
            }
        }

        NotificationManagerCompat.from(context)
                .notify(1001, builder.build());
    }
}
