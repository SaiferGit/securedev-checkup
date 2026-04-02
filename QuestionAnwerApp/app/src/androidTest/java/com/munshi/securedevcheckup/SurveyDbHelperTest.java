package com.munshi.securedevcheckup;

import android.content.Context;

import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

@RunWith(AndroidJUnit4.class)
public class SurveyDbHelperTest {

    private Context context;
    private SurveyDbHelper dbHelper;

    @Before
    public void setUp() {
        context = ApplicationProvider.getApplicationContext();
        context.deleteDatabase("security_checkup.db");
        dbHelper = new SurveyDbHelper(context);
    }

    @After
    public void tearDown() {
        dbHelper.close();
        context.deleteDatabase("security_checkup.db");
    }

    @Test
    public void insertSurveyResult_increasesSubmissionCount() {
        int before = dbHelper.getTotalSubmissionCount();

        long id = dbHelper.insertSurveyResult(10, 12, 14, 16, 52);

        int after = dbHelper.getTotalSubmissionCount();

        assertTrue(id != -1);
        assertEquals(before + 1, after);
    }

    @Test
    public void getAverageScore_returnsCorrectAverage() {
        dbHelper.insertSurveyResult(10, 12, 14, 16, 52);
        dbHelper.insertSurveyResult(20, 18, 16, 14, 68);

        assertEquals(15.0, dbHelper.getAverageScore(SurveyDbHelper.COLUMN_DESIGN_SCORE), 0.01);
        assertEquals(15.0, dbHelper.getAverageScore(SurveyDbHelper.COLUMN_IMPLEMENTATION_SCORE), 0.01);
        assertEquals(15.0, dbHelper.getAverageScore(SurveyDbHelper.COLUMN_TESTING_SCORE), 0.01);
        assertEquals(15.0, dbHelper.getAverageScore(SurveyDbHelper.COLUMN_API_SCORE), 0.01);
        assertEquals(60.0, dbHelper.getAverageScore(SurveyDbHelper.COLUMN_TOTAL_SCORE), 0.01);
    }
}