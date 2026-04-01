package com.example.questionanwerapp;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.scwang.wave.MultiWaveHeader;

import java.util.Locale;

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

        applySummaryStyling(totalSubmissions);

        bindStatsCard(
                R.id.card_avg_total,
                "Average Overall Score",
                formatAverage(averageTotal) + " / 80",
                getOverallLevelFromAverage(averageTotal),
                getAccentColorForOverallAverage(averageTotal),
                getSoftColorForOverallAverage(averageTotal)
        );

        bindStatsCard(
                R.id.card_avg_design,
                "Average Design Score",
                formatAverage(averageDesign) + " / 20",
                getSectionLevelFromAverage(averageDesign),
                getAccentColorForSectionAverage(averageDesign),
                getSoftColorForSectionAverage(averageDesign)
        );

        bindStatsCard(
                R.id.card_avg_implementation,
                "Average Implementation Score",
                formatAverage(averageImplementation) + " / 20",
                getSectionLevelFromAverage(averageImplementation),
                getAccentColorForSectionAverage(averageImplementation),
                getSoftColorForSectionAverage(averageImplementation)
        );

        bindStatsCard(
                R.id.card_avg_testing,
                "Average Testing Score",
                formatAverage(averageTesting) + " / 20",
                getSectionLevelFromAverage(averageTesting),
                getAccentColorForSectionAverage(averageTesting),
                getSoftColorForSectionAverage(averageTesting)
        );

        bindStatsCard(
                R.id.card_avg_api,
                "Average API Score",
                formatAverage(averageApi) + " / 20",
                getSectionLevelFromAverage(averageApi),
                getAccentColorForSectionAverage(averageApi),
                getSoftColorForSectionAverage(averageApi)
        );
    }

    private void applySummaryStyling(int totalSubmissions) {
        View summaryCard = findViewById(R.id.tv_stats_heading);

        int accentColor;
        int softColor;

        if (totalSubmissions == 0) {
            accentColor = Color.parseColor("#666666");
            softColor = Color.parseColor("#F1F1F1");
        } else if (totalSubmissions < 3) {
            accentColor = Color.parseColor("#D98C1F");
            softColor = Color.parseColor("#FFF4E3");
        } else {
            accentColor = Color.parseColor("#2E9E5B");
            softColor = Color.parseColor("#E7F6EC");
        }

        totalSubmissionsView.setTextColor(Color.WHITE);

        if (summaryCard != null && summaryCard.getBackground() != null) {
            summaryCard.getBackground().mutate().setTint(softColor);
        }
    }

    private void bindStatsCard(int cardId,
                               String title,
                               String value,
                               String level,
                               int accentColor,
                               int softColor) {

        View card = findViewById(cardId);
        if (card == null) return;

        TextView titleView = card.findViewById(R.id.tv_stats_card_title);
        TextView valueView = card.findViewById(R.id.tv_stats_card_value);
        TextView levelView = card.findViewById(R.id.tv_stats_card_level);

        titleView.setText(title);
        valueView.setText(value);
        levelView.setText(level);

        valueView.setTextColor(accentColor);
        levelView.setTextColor(accentColor);

        if (card.getBackground() != null) {
            card.getBackground().mutate().setTint(softColor);
        }
    }

    private String formatAverage(double value) {
        return String.format(Locale.US, "%.1f", value);
    }

    private String getSectionLevelFromAverage(double average) {
        if (average <= 8.0) {
            return "Low";
        } else if (average <= 14.0) {
            return "Medium";
        } else {
            return "High";
        }
    }

    private String getOverallLevelFromAverage(double average) {
        if (average <= 32.0) {
            return "Low";
        } else if (average <= 56.0) {
            return "Medium";
        } else {
            return "High";
        }
    }

    private int getAccentColorForSectionAverage(double average) {
        if (average <= 8.0) {
            return Color.parseColor("#C94A4A");
        } else if (average <= 14.0) {
            return Color.parseColor("#D98C1F");
        } else {
            return Color.parseColor("#2E9E5B");
        }
    }

    private int getSoftColorForSectionAverage(double average) {
        if (average <= 8.0) {
            return Color.parseColor("#FCE8E8");
        } else if (average <= 14.0) {
            return Color.parseColor("#FFF4E3");
        } else {
            return Color.parseColor("#E7F6EC");
        }
    }

    private int getAccentColorForOverallAverage(double average) {
        if (average <= 32.0) {
            return Color.parseColor("#C94A4A");
        } else if (average <= 56.0) {
            return Color.parseColor("#D98C1F");
        } else {
            return Color.parseColor("#2E9E5B");
        }
    }

    private int getSoftColorForOverallAverage(double average) {
        if (average <= 32.0) {
            return Color.parseColor("#FCE8E8");
        } else if (average <= 56.0) {
            return Color.parseColor("#FFF4E3");
        } else {
            return Color.parseColor("#E7F6EC");
        }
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