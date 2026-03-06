package com.example.travelassist.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class TripDatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "Trips.db";
    private static final int DB_VERSION = 1;

    public TripDatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL("CREATE TABLE trips (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "days TEXT," +
                "startLocation TEXT," +
                "endLocation TEXT," +
                "tripDate TEXT," +
                "note TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) { }

    // ✅ FINAL INSERT METHOD (STRING BASED — NO ERRORS)
    public void insertTrip(String days,
                           String startLocation,
                           String endLocation,
                           String tripDate,
                           String note) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues cv = new ContentValues();
        cv.put("days", days);
        cv.put("startLocation", startLocation);
        cv.put("endLocation", endLocation);
        cv.put("tripDate", tripDate);
        cv.put("note", note);

        db.insert("trips", null, cv);
    }
}
