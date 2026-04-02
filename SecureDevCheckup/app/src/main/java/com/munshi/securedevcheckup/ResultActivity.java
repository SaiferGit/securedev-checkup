package com.munshi.securedevcheckup;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.scwang.wave.MultiWaveHeader;

public class ResultActivity extends AppCompatActivity {

    private Toolbar toolbar;
    private MultiWaveHeader waveHeader;

    private TextView totalScoreView;
    private TextView overallLevelView;

    private Button statsButton;
    private Button homeButton;

    private View designCard;
    private View implementationCard;
    private View testingCard;
    private View apiCard;

    private int designScore;
    private int implementationScore;
    private int testingScore;
    private int apiScore;
    private int totalScore;

    private SurveyDbHelper dbHelper;
    private boolean resultSaved = false;

    private View loadingOverlay;
    private TextView loadingTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        dbHelper = new SurveyDbHelper(this);

        initViews();
        setupHeader();
        readIntentData();
        saveResultIfNeeded();
        populateSummary();
        populateSectionCards();
        setupClickListeners();
    }

    private void initViews() {
        loadingOverlay = findViewById(R.id.loading_overlay);
        loadingTextView = findViewById(R.id.loading_text);

        toolbar = findViewById(R.id.result_toolbar);
        waveHeader = findViewById(R.id.result_waveHeader);

        totalScoreView = findViewById(R.id.tv_total_score);
        overallLevelView = findViewById(R.id.tv_overall_level);

        statsButton = findViewById(R.id.btn_result_stats);
        homeButton = findViewById(R.id.btn_result_home);

        designCard = findViewById(R.id.card_design);
        implementationCard = findViewById(R.id.card_implementation);
        testingCard = findViewById(R.id.card_testing);
        apiCard = findViewById(R.id.card_api);
    }

    private void showLoadingOverlay(String message) {
        if (loadingOverlay != null) {
            loadingOverlay.setVisibility(View.VISIBLE);
            loadingOverlay.setAlpha(0f);
            loadingOverlay.animate().alpha(1f).setDuration(180).start();
        }

        if (loadingTextView != null) {
            loadingTextView.setText(message);
        }
    }

    private void hideLoadingOverlay() {
        if (loadingOverlay != null) {
            loadingOverlay.setVisibility(View.GONE);
        }
    }

    private void setupHeader() {
        if (toolbar != null) {
            setSupportActionBar(toolbar);

            if (getSupportActionBar() != null) {
                getSupportActionBar().setDisplayShowTitleEnabled(false);
            }
        }

        if (waveHeader != null) {
            waveHeader.setColorAlpha(0.5f);
            waveHeader.setVelocity(5f);
            waveHeader.setProgress(1f);
            waveHeader.setGradientAngle(45);
            waveHeader.setWaveHeight(55);
        }
    }

    private void readIntentData() {
        Intent intent = getIntent();

        designScore = intent.getIntExtra("designScore", 0);
        implementationScore = intent.getIntExtra("implementationScore", 0);
        testingScore = intent.getIntExtra("testingScore", 0);
        apiScore = intent.getIntExtra("apiScore", 0);
        totalScore = intent.getIntExtra("totalScore", 0);
    }

    private void saveResultIfNeeded() {
        if (!resultSaved) {
            long insertedId = dbHelper.insertSurveyResult(
                    designScore,
                    implementationScore,
                    testingScore,
                    apiScore,
                    totalScore
            );

            resultSaved = insertedId != -1;
        }
    }

    private void populateSummary() {
        totalScoreView.setText(totalScore + " / 80");

        String overallLevel = getOverallLevel(totalScore);
        overallLevelView.setText(overallLevel);

        int overallAccentColor = getAccentColorForOverallScore(totalScore);
        int overallSoftColor = getSoftColorForOverallScore(totalScore);

        totalScoreView.setTextColor(Color.WHITE);
        overallLevelView.setTextColor(overallAccentColor);

        View summaryCard = findViewById(R.id.tv_result_title);
        if (summaryCard != null && summaryCard.getBackground() != null) {
            summaryCard.getBackground().mutate().setTint(overallSoftColor);
        }
    }

    private void populateSectionCards() {
        bindFlipCard(
                designCard,
                "Design Stage",
                designScore,
                20,
                getSectionLevel(designScore),
                getSectionRecommendation("Design", designScore)
        );

        bindFlipCard(
                implementationCard,
                "Implementation Stage",
                implementationScore,
                20,
                getSectionLevel(implementationScore),
                getSectionRecommendation("Implementation", implementationScore)
        );

        bindFlipCard(
                testingCard,
                "Testing and Code Review",
                testingScore,
                20,
                getSectionLevel(testingScore),
                getSectionRecommendation("Testing", testingScore)
        );

        bindFlipCard(
                apiCard,
                "API Usage and Tools",
                apiScore,
                20,
                getSectionLevel(apiScore),
                getSectionRecommendation("API Usage", apiScore)
        );
    }

    private void bindFlipCard(View cardRoot, String title, int score, int maxScore, String level, String recommendation) {
        if (cardRoot == null) return;

        View frontSide = cardRoot.findViewById(R.id.card_front);
        View backSide = cardRoot.findViewById(R.id.card_back);

        TextView frontTitle = cardRoot.findViewById(R.id.tv_card_section_title);
        TextView frontScore = cardRoot.findViewById(R.id.tv_card_score);
        TextView frontLevel = cardRoot.findViewById(R.id.tv_card_level);

        TextView backTitle = cardRoot.findViewById(R.id.tv_card_back_title);
        TextView backRecommendation = cardRoot.findViewById(R.id.tv_card_recommendation);

        frontTitle.setText(title);
        frontScore.setText(score + " / " + maxScore);
        frontLevel.setText(level);

        backTitle.setText(title);
        backRecommendation.setText(recommendation);

        int accentColor = getAccentColorForSectionScore(score);
        int softColor = getSoftColorForSectionScore(score);

        frontScore.setTextColor(accentColor);
        frontLevel.setTextColor(accentColor);
        backTitle.setTextColor(accentColor);

        if (frontSide != null && frontSide.getBackground() != null) {
            frontSide.getBackground().mutate().setTint(softColor);
        }

        if (backSide != null && backSide.getBackground() != null) {
            backSide.getBackground().mutate().setTint(softColor);
        }

        backSide.setVisibility(View.GONE);
        cardRoot.setTag(Boolean.FALSE);

        float scale = getResources().getDisplayMetrics().density;
        cardRoot.setCameraDistance(8000 * scale);

        cardRoot.setOnClickListener(v -> flipCard(cardRoot, frontSide, backSide));
    }

    private int getAccentColorForSectionScore(int score) {
        if (score <= 8) {
            return Color.parseColor("#C94A4A"); // low
        } else if (score <= 14) {
            return Color.parseColor("#D98C1F"); // medium
        } else {
            return Color.parseColor("#2E9E5B"); // high
        }
    }

    private int getSoftColorForSectionScore(int score) {
        if (score <= 8) {
            return Color.parseColor("#FCE8E8"); // soft red
        } else if (score <= 14) {
            return Color.parseColor("#FFF4E3"); // soft orange
        } else {
            return Color.parseColor("#E7F6EC"); // soft green
        }
    }

    private int getAccentColorForOverallScore(int score) {
        if (score <= 32) {
            return Color.parseColor("#C94A4A");
        } else if (score <= 56) {
            return Color.parseColor("#D98C1F");
        } else {
            return Color.parseColor("#2E9E5B");
        }
    }

    private int getSoftColorForOverallScore(int score) {
        if (score <= 32) {
            return Color.parseColor("#FCE8E8");
        } else if (score <= 56) {
            return Color.parseColor("#FFF4E3");
        } else {
            return Color.parseColor("#E7F6EC");
        }
    }

    private void flipCard(View root, View front, View back) {
        boolean showingBack = (Boolean) root.getTag();

        View visibleSide = showingBack ? back : front;
        View hiddenSide = showingBack ? front : back;

        visibleSide.animate()
                .rotationY(90f)
                .setDuration(150)
                .setInterpolator(new AccelerateDecelerateInterpolator())
                .withEndAction(() -> {
                    visibleSide.setVisibility(View.GONE);
                    visibleSide.setRotationY(0f);

                    hiddenSide.setRotationY(-90f);
                    hiddenSide.setVisibility(View.VISIBLE);

                    hiddenSide.animate()
                            .rotationY(0f)
                            .setDuration(150)
                            .setInterpolator(new AccelerateDecelerateInterpolator())
                            .start();

                    root.setTag(!showingBack);
                })
                .start();
    }

    private String getOverallLevel(int score) {
        if (score <= 32) {
            return "Low";
        } else if (score <= 56) {
            return "Medium";
        } else {
            return "High";
        }
    }

    private String getSectionLevel(int score) {
        if (score <= 8) {
            return "Low";
        } else if (score <= 14) {
            return "Medium";
        } else {
            return "High";
        }
    }

    private String getSectionRecommendation(String sectionName, int score) {
        if ("Design".equals(sectionName)) {
            if (score <= 8) {
                return "You are not considering security early enough. Start including threat modeling and sensitive data planning during design.";
            } else if (score <= 14) {
                return "You sometimes include security during design. Make security a more consistent part of planning discussions.";
            } else {
                return "You actively consider security during design. Continue maintaining this strong early-stage practice.";
            }
        }

        if ("Implementation".equals(sectionName)) {
            if (score <= 8) {
                return "Security is not strongly reflected in coding practices. Focus more on secure coding and checking third-party components.";
            } else if (score <= 14) {
                return "Your implementation practices show some security awareness, but consistency can still improve.";
            } else {
                return "Your implementation practices reflect strong security awareness. Continue following secure coding habits.";
            }
        }

        if ("Testing".equals(sectionName)) {
            if (score <= 8) {
                return "Security validation is weak. Add stronger testing, review, and tool-based checks before deployment.";
            } else if (score <= 14) {
                return "Some testing and review practices are present, but security validation should be more consistent.";
            } else {
                return "You show strong security testing and review behavior. Keep maintaining this practice.";
            }
        }

        if ("API Usage".equals(sectionName)) {
            if (score <= 8) {
                return "API-related security awareness is low. Review API behavior more carefully and rely on official documentation.";
            } else if (score <= 14) {
                return "You show moderate awareness of API security, but there is room to improve verification and safe usage.";
            } else {
                return "You demonstrate strong API security awareness. Continue validating inputs and understanding API implications.";
            }
        }

        return "No recommendation available.";
    }

    private void setupClickListeners() {
        homeButton.setOnClickListener(v -> {
            Intent intent = new Intent(ResultActivity.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });

        statsButton.setOnClickListener(v -> {
            showLoadingOverlay("Loading statistics...");

            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                startActivity(new Intent(ResultActivity.this, StatsActivity.class));
            }, 700);
        });
    }
}
