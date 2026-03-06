package com.example.travelassist.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.*;
import android.database.sqlite.SQLiteDatabase;

public class BudgetDatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "BudgetDB";
    private static final int DB_VERSION = 1;

    public BudgetDatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL("CREATE TABLE budget (" +
                "category TEXT PRIMARY KEY," +
                "amount REAL)");

        // Default categories
        insertDefault(db, "Food");
        insertDefault(db, "Lifestyle");
        insertDefault(db, "Personal");
        insertDefault(db, "Travel");
        insertDefault(db, "Stay");
    }

    private void insertDefault(SQLiteDatabase db, String cat){
        ContentValues cv = new ContentValues();
        cv.put("category", cat);
        cv.put("amount", 0);
        db.insert("budget", null, cv);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldV, int newV) {}

    // ⭐ Add Expense
    public void addExpense(String category, double amount){

        SQLiteDatabase db = this.getWritableDatabase();

        Cursor c = db.rawQuery(
                "SELECT amount FROM budget WHERE category=?",
                new String[]{category});

        if(c.moveToFirst()){
            double current = c.getDouble(0);
            double newTotal = current + amount;

            ContentValues cv = new ContentValues();
            cv.put("amount", newTotal);

            db.update("budget", cv, "category=?",
                    new String[]{category});
        }

        c.close();
    }

    // ⭐ Get Category Amount
    public double getAmount(String category){

        SQLiteDatabase db = this.getReadableDatabase();

        Cursor c = db.rawQuery(
                "SELECT amount FROM budget WHERE category=?",
                new String[]{category});

        double amt = 0;

        if(c.moveToFirst()){
            amt = c.getDouble(0);
        }

        c.close();
        return amt;
    }
}
