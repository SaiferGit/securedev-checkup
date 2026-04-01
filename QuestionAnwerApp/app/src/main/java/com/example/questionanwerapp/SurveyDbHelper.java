package com.example.questionanwerapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class SurveyDbHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "security_checkup.db";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_RESULTS = "survey_results";

    public static final String COLUMN_ID = "id";
    public static final String COLUMN_DESIGN_SCORE = "design_score";
    public static final String COLUMN_IMPLEMENTATION_SCORE = "implementation_score";
    public static final String COLUMN_TESTING_SCORE = "testing_score";
    public static final String COLUMN_API_SCORE = "api_score";
    public static final String COLUMN_TOTAL_SCORE = "total_score";
    public static final String COLUMN_SUBMITTED_AT = "submitted_at";

    public SurveyDbHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTableQuery =
                "CREATE TABLE " + TABLE_RESULTS + " (" +
                        COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        COLUMN_DESIGN_SCORE + " INTEGER NOT NULL, " +
                        COLUMN_IMPLEMENTATION_SCORE + " INTEGER NOT NULL, " +
                        COLUMN_TESTING_SCORE + " INTEGER NOT NULL, " +
                        COLUMN_API_SCORE + " INTEGER NOT NULL, " +
                        COLUMN_TOTAL_SCORE + " INTEGER NOT NULL, " +
                        COLUMN_SUBMITTED_AT + " INTEGER NOT NULL" +
                        ");";

        db.execSQL(createTableQuery);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_RESULTS);
        onCreate(db);
    }

    public long insertSurveyResult(int designScore,
                                   int implementationScore,
                                   int testingScore,
                                   int apiScore,
                                   int totalScore) {

        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put(COLUMN_DESIGN_SCORE, designScore);
        values.put(COLUMN_IMPLEMENTATION_SCORE, implementationScore);
        values.put(COLUMN_TESTING_SCORE, testingScore);
        values.put(COLUMN_API_SCORE, apiScore);
        values.put(COLUMN_TOTAL_SCORE, totalScore);
        values.put(COLUMN_SUBMITTED_AT, System.currentTimeMillis());

        return db.insert(TABLE_RESULTS, null, values);
    }

    public int getTotalSubmissionCount() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT COUNT(*) FROM " + TABLE_RESULTS,
                null
        );

        int count = 0;
        if (cursor.moveToFirst()) {
            count = cursor.getInt(0);
        }
        cursor.close();
        return count;
    }

    public double getAverageScore(String columnName) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT AVG(" + columnName + ") FROM " + TABLE_RESULTS,
                null
        );

        double average = 0.0;
        if (cursor.moveToFirst() && !cursor.isNull(0)) {
            average = cursor.getDouble(0);
        }
        cursor.close();
        return average;
    }
}