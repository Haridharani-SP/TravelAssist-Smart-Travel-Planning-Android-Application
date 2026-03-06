package com.example.travelassist.activities;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.travelassist.R;
import com.example.travelassist.database.TripDatabaseHelper;
import com.example.travelassist.notifications.ReminderReceiver;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class TripDetailsActivity extends AppCompatActivity {

    EditText inputDays, inputStartLocation, inputEndLocation, inputStartDate, inputNote;
    Button btnSaveTripDetails;

    TripDatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trip_details);

        inputDays = findViewById(R.id.inputDays);
        inputStartLocation = findViewById(R.id.inputStartLocation);
        inputEndLocation = findViewById(R.id.inputEndLocation);
        inputStartDate = findViewById(R.id.inputStartDate);
        inputNote = findViewById(R.id.inputNote);
        btnSaveTripDetails = findViewById(R.id.btnSaveTripDetails);

        dbHelper = new TripDatabaseHelper(this);

        btnSaveTripDetails.setOnClickListener(v -> saveTrip());
    }

    private void saveTrip() {

        String days = inputDays.getText().toString().trim();
        String startLoc = inputStartLocation.getText().toString().trim();
        String endLoc = inputEndLocation.getText().toString().trim();
        String startDate = inputStartDate.getText().toString().trim();
        String note = inputNote.getText().toString().trim();

        if(days.isEmpty() || startLoc.isEmpty() || endLoc.isEmpty() || startDate.isEmpty()){
            Toast.makeText(this,"Fill all fields",Toast.LENGTH_SHORT).show();
            return;
        }

        // ✅ Save to DB (STRING VERSION)
        dbHelper.insertTrip(days, startLoc, endLoc, startDate, note);

        setReminder(startDate, note);

        Toast.makeText(this,"Trip Saved + Reminder Set",Toast.LENGTH_LONG).show();

        finish();
    }

    private void setReminder(String dateString, String note){

        try {

            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
            Date date = sdf.parse(dateString);

            if(date == null) return;

            long triggerTime = date.getTime();

            Intent intent = new Intent(this, ReminderReceiver.class);
            intent.putExtra("note", note);

            PendingIntent pendingIntent = PendingIntent.getBroadcast(
                    this,
                    200,
                    intent,
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
            );

            AlarmManager alarmManager = (AlarmManager) getSystemService(ALARM_SERVICE);

            if(alarmManager == null) return;

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {

                if (alarmManager.canScheduleExactAlarms()) {
                    alarmManager.setExact(AlarmManager.RTC_WAKEUP, triggerTime, pendingIntent);
                } else {
                    alarmManager.set(AlarmManager.RTC_WAKEUP, triggerTime, pendingIntent);
                }

            } else {
                alarmManager.setExact(AlarmManager.RTC_WAKEUP, triggerTime, pendingIntent);
            }

        } catch (Exception e){
            e.printStackTrace();
        }
    }
}
