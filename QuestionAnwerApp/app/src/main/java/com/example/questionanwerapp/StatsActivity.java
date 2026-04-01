package com.example.questionanwerapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.scwang.wave.MultiWaveHeader;

public class StatsActivity extends AppCompatActivity {

    private Toolbar toolbar;
    private MultiWaveHeader waveHeader;

    private TextView totalSubmissionsView;
    private Button homeButton;

    private SurveyDbHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stats);

        dbHelper = new SurveyDbHelper(this);

        initViews();
        setupHeader();
        loadStats();
        setupClickListeners();
    }

    private void initViews() {
        toolbar = findViewById(R.id.stats_toolbar);
        waveHeader = findViewById(R.id.stats_waveHeader);

        totalSubmissionsView = findViewById(R.id.tv_total_submissions);
        homeButton = findViewById(R.id.btn_stats_home);
    }

    private void setupHeader() {
        if (toolbar != null) {
            setSupportActionBar(toolbar);
        }

        if (waveHeader != null) {
            waveHeader.setColorAlpha(0.5f);
            waveHeader.setVelocity(5f);
            waveHeader.setProgress(1f);
            waveHeader.setGradientAngle(45);
            waveHeader.setWaveHeight(55);
        }
    }

    private void loadStats() {
        int totalSubmissions = dbHelper.getTotalSubmissionCount();
        double averageTotal = dbHelper.getAverageScore(SurveyDbHelper.COLUMN_TOTAL_SCORE);
        double averageDesign = dbHelper.getAverageScore(SurveyDbHelper.COLUMN_DESIGN_SCORE);
        double averageImplementation = dbHelper.getAverageScore(SurveyDbHelper.COLUMN_IMPLEMENTATION_SCORE);
        double averageTesting = dbHelper.getAverageScore(SurveyDbHelper.COLUMN_TESTING_SCORE);
        double averageApi = dbHelper.getAverageScore(SurveyDbHelper.COLUMN_API_SCORE);

        totalSubmissionsView.setText("Total submissions: " + totalSubmissions);

        bindStatsCard(R.id.card_avg_total, "Average Overall Score", formatAverage(averageTotal) + " / 80");
        bindStatsCard(R.id.card_avg_design, "Average Design Score", formatAverage(averageDesign) + " / 20");
        bindStatsCard(R.id.card_avg_implementation, "Average Implementation Score", formatAverage(averageImplementation) + " / 20");
        bindStatsCard(R.id.card_avg_testing, "Average Testing Score", formatAverage(averageTesting) + " / 20");
        bindStatsCard(R.id.card_avg_api, "Average API Score", formatAverage(averageApi) + " / 20");
    }

    private void bindStatsCard(int cardId, String title, String value) {
        View card = findViewById(cardId);
        if (card == null) return;

        TextView titleView = card.findViewById(R.id.tv_stats_card_title);
        TextView valueView = card.findViewById(R.id.tv_stats_card_value);

        titleView.setText(title);
        valueView.setText(value);
    }

    private String formatAverage(double value) {
        return String.format("%.1f", value);
    }

    private void setupClickListeners() {
        homeButton.setOnClickListener(v -> {
            Intent intent = new Intent(StatsActivity.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }
}