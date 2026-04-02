package com.munshi.securedevcheckup;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;
import android.os.Handler;
import android.os.Looper;

import com.scwang.wave.MultiWaveHeader;
import android.view.animation.AccelerateDecelerateInterpolator;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class QuestionActivity extends AppCompatActivity {

    private Button answer1, answer2, answer3, answer4, answer5;
    private Button nextButton, previousButton;

    private TextView questionView, counterView;
    private TextView sectionTab1, sectionTab2, sectionTab3, sectionTab4;

    private Toolbar toolbar;
    private MultiWaveHeader waveHeader;

    private final List<QuestionModel> questions = new ArrayList<>();
    private int currentPosition = 0;

    private final String[] bgList = {
            "#CF9A41", "#EE9198", "#FFAD00", "#6C3C26", "#C7A338", "#7E412E", "#522B1A",
            "#2C112A", "#044660", "#08B3AB", "#000000", "#BB5769", "#00496A", "#776CB2",
            "#CCBCA5", "#31273B", "#CDD6D5", "#33444E", "#A33A47", "#050B2B", "#495B53", "#002540"
    };

    private final Random random = new Random();

    private View loadingOverlay;
    private TextView loadingTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_question);

        initViews();
        setupHeader();
        loadQuestions();
        setupClickListeners();

        if (!questions.isEmpty()) {
            showQuestion(currentPosition);
        }
    }

    private void initViews() {
        loadingOverlay = findViewById(R.id.loading_overlay);
        loadingTextView = findViewById(R.id.loading_text);

        answer1 = findViewById(R.id.answer_button1);
        answer2 = findViewById(R.id.answer_button2);
        answer3 = findViewById(R.id.answer_button3);
        answer4 = findViewById(R.id.answer_button4);
        answer5 = findViewById(R.id.answer_button5);

        nextButton = findViewById(R.id.button6);
        previousButton = findViewById(R.id.button5);

        questionView = findViewById(R.id.question_textView);
        counterView = findViewById(R.id.question_countView);

        sectionTab1 = findViewById(R.id.section_tab_1);
        sectionTab2 = findViewById(R.id.section_tab_2);
        sectionTab3 = findViewById(R.id.section_tab_3);
        sectionTab4 = findViewById(R.id.section_tab_4);

        waveHeader = findViewById(R.id.waveHeader);
        toolbar = findViewById(R.id.question_toolbar);

        nextButton.setEnabled(false);
        nextButton.setAlpha(0.5f);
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
            waveHeader.setColorAlpha(.5f);
            waveHeader.setVelocity(5f);
            waveHeader.setProgress(1f);
            waveHeader.setGradientAngle(45);
            waveHeader.setWaveHeight(65);
        }

        applyDynamicHeaderColor();
    }

    private void applyDynamicHeaderColor() {
        int randomIndex = random.nextInt(bgList.length);

        try {
            int parsedColor = Color.parseColor(bgList[randomIndex]);

            if (waveHeader != null) {
                waveHeader.setStartColor(parsedColor);
                waveHeader.setCloseColor(parsedColor);
            }

            if (toolbar != null) {
                toolbar.setBackgroundColor(parsedColor);
            }

            applyStatusBarColor(parsedColor);

            if (nextButton != null) {
                nextButton.setBackgroundTintList(ColorStateList.valueOf(parsedColor));
            }

        } catch (Exception e) {
            Log.d("QuestionActivity", "Color parse failed", e);
        }
    }

    private void setupClickListeners() {
        answer1.setOnClickListener(v -> onOptionSelected(0));
        answer2.setOnClickListener(v -> onOptionSelected(1));
        answer3.setOnClickListener(v -> onOptionSelected(2));
        answer4.setOnClickListener(v -> onOptionSelected(3));
        answer5.setOnClickListener(v -> onOptionSelected(4));

        nextButton.setOnClickListener(v -> goToNextQuestion());
        previousButton.setOnClickListener(v -> goToPreviousQuestion());
    }

    private void loadQuestions() {
        questions.clear();

        questions.add(new QuestionModel(
                "I consider security requirements during the design phase of a project.",
                QuestionModel.SectionType.DESIGN,
                false,
                "Never", "Rarely", "Sometimes", "Often", "Always"
        ));

        questions.add(new QuestionModel(
                "I think about possible security threats before starting implementation.",
                QuestionModel.SectionType.DESIGN,
                false,
                "Never", "Rarely", "Sometimes", "Often", "Always"
        ));

        questions.add(new QuestionModel(
                "Security is discussed during design meetings in my team.",
                QuestionModel.SectionType.DESIGN,
                false,
                "Never", "Rarely", "Sometimes", "Often", "Always"
        ));

        questions.add(new QuestionModel(
                "I consider how sensitive data will be handled during system design.",
                QuestionModel.SectionType.DESIGN,
                false,
                "Never", "Rarely", "Sometimes", "Often", "Always"
        ));

        questions.add(new QuestionModel(
                "I follow secure coding practices while implementing features.",
                QuestionModel.SectionType.IMPLEMENTATION,
                false,
                "Never", "Rarely", "Sometimes", "Often", "Always"
        ));

        questions.add(new QuestionModel(
                "I stay informed about common security vulnerabilities such as SQL injection and XSS.",
                QuestionModel.SectionType.IMPLEMENTATION,
                false,
                "Never", "Rarely", "Sometimes", "Often", "Always"
        ));

        questions.add(new QuestionModel(
                "I verify the security of third-party libraries before using them.",
                QuestionModel.SectionType.IMPLEMENTATION,
                false,
                "Never", "Rarely", "Sometimes", "Often", "Always"
        ));

        questions.add(new QuestionModel(
                "I feel responsible for ensuring the security of the code I write.",
                QuestionModel.SectionType.IMPLEMENTATION,
                false,
                "Never", "Rarely", "Sometimes", "Often", "Always"
        ));

        questions.add(new QuestionModel(
                "I perform security-related testing such as input validation and edge case testing.",
                QuestionModel.SectionType.TESTING_REVIEW,
                false,
                "Never", "Rarely", "Sometimes", "Often", "Always"
        ));

        questions.add(new QuestionModel(
                "My code is reviewed for potential security issues.",
                QuestionModel.SectionType.TESTING_REVIEW,
                false,
                "Never", "Rarely", "Sometimes", "Often", "Always"
        ));

        questions.add(new QuestionModel(
                "I use tools to identify security vulnerabilities in my code.",
                QuestionModel.SectionType.TESTING_REVIEW,
                false,
                "Never", "Rarely", "Sometimes", "Often", "Always"
        ));

        questions.add(new QuestionModel(
                "I fix security issues before deploying the application.",
                QuestionModel.SectionType.TESTING_REVIEW,
                false,
                "Never", "Rarely", "Sometimes", "Often", "Always"
        ));

        questions.add(new QuestionModel(
                "I understand the security implications of APIs before using them.",
                QuestionModel.SectionType.API_USAGE,
                false,
                "Never", "Rarely", "Sometimes", "Often", "Always"
        ));

        questions.add(new QuestionModel(
                "I rely on APIs without verifying their security behavior.",
                QuestionModel.SectionType.API_USAGE,
                true,
                "Never", "Rarely", "Sometimes", "Often", "Always"
        ));

        questions.add(new QuestionModel(
                "I validate inputs when using APIs or system functions.",
                QuestionModel.SectionType.API_USAGE,
                false,
                "Never", "Rarely", "Sometimes", "Often", "Always"
        ));

        questions.add(new QuestionModel(
                "I follow official documentation when making security-related decisions.",
                QuestionModel.SectionType.API_USAGE,
                false,
                "Never", "Rarely", "Sometimes", "Often", "Always"
        ));
    }

    private void showQuestion(int position) {
        QuestionModel currentQuestion = questions.get(position);

        questionView.setText(currentQuestion.getQuestionText());
        counterView.setText((position + 1) + " / " + questions.size());

        List<String> options = currentQuestion.getOptions();

        answer1.setText(options.get(0));
        answer2.setText(options.get(1));
        answer3.setText(options.get(2));
        answer4.setText(options.get(3));
        answer5.setText(options.get(4));

        updateSectionTabs(currentQuestion.getSectionType());
        restoreSelectedOption(currentQuestion);
        updateNavigationButtons();
        applyDynamicHeaderColor();
    }

    private void onOptionSelected(int selectedIndex) {
        QuestionModel currentQuestion = questions.get(currentPosition);
        currentQuestion.setSelectedOptionIndex(selectedIndex);

        updateOptionSelectionUI(selectedIndex);

        nextButton.setEnabled(true);
        nextButton.setAlpha(1f);
    }

    private void restoreSelectedOption(QuestionModel question) {
        int selectedIndex = question.getSelectedOptionIndex();

        if (selectedIndex >= 0) {
            updateOptionSelectionUI(selectedIndex);
            nextButton.setEnabled(true);
            nextButton.setAlpha(1f);
        } else {
            clearOptionSelectionUI();
            nextButton.setEnabled(false);
            nextButton.setAlpha(0.5f);
        }
    }

    private void updateOptionSelectionUI(int selectedIndex) {
        Button[] buttons = {answer1, answer2, answer3, answer4, answer5};

        for (int i = 0; i < buttons.length; i++) {
            Button button = buttons[i];
            boolean isSelected = i == selectedIndex;
            button.setSelected(isSelected);

            if (isSelected) {
                button.setTextColor(Color.parseColor("#0F2B5B"));
            } else {
                button.setTextColor(Color.parseColor("#111111"));
            }
        }
    }

    private void clearOptionSelectionUI() {
        Button[] buttons = {answer1, answer2, answer3, answer4, answer5};

        for (Button button : buttons) {
            button.setSelected(false);
            button.setTextColor(Color.parseColor("#111111"));
        }
    }

    private void goToNextQuestion() {
        if (currentPosition < questions.size() - 1) {
            currentPosition++;
            animateQuestionChange(() -> showQuestion(currentPosition));
        } else {
            openResultsScreen();
        }
    }

    private void goToPreviousQuestion() {
        if (currentPosition > 0) {
            currentPosition--;
            animateQuestionChange(() -> showQuestion(currentPosition));
        }
    }

    private void updateNavigationButtons() {
        previousButton.setVisibility(currentPosition == 0 ? Button.INVISIBLE : Button.VISIBLE);

        QuestionModel currentQuestion = questions.get(currentPosition);
        boolean hasSelection = currentQuestion.hasSelection();

        nextButton.setEnabled(hasSelection);
        nextButton.setAlpha(hasSelection ? 1f : 0.5f);

        if (currentPosition == questions.size() - 1) {
            nextButton.setText("Finish");
        } else {
            nextButton.setText("Next");
        }
    }

    private void updateSectionTabs(QuestionModel.SectionType sectionType) {
        resetAllTabs();

        switch (sectionType) {
            case DESIGN:
                setActiveTab(sectionTab1);
                break;
            case IMPLEMENTATION:
                setActiveTab(sectionTab2);
                break;
            case TESTING_REVIEW:
                setActiveTab(sectionTab3);
                break;
            case API_USAGE:
                setActiveTab(sectionTab4);
                break;
        }
    }

    private void resetAllTabs() {
        setInactiveTab(sectionTab1);
        setInactiveTab(sectionTab2);
        setInactiveTab(sectionTab3);
        setInactiveTab(sectionTab4);
    }

    private void setActiveTab(TextView tab) {
        tab.setBackground(ContextCompat.getDrawable(this, R.drawable.bg_section_tab_active));
        tab.setTextColor(Color.WHITE);
    }

    private void setInactiveTab(TextView tab) {
        tab.setBackground(ContextCompat.getDrawable(this, R.drawable.bg_section_tab_inactive));
        tab.setTextColor(Color.parseColor("#D9E4FF"));
    }

    private void openResultsScreen() {
        int designScore = calculateSectionScore(QuestionModel.SectionType.DESIGN);
        int implementationScore = calculateSectionScore(QuestionModel.SectionType.IMPLEMENTATION);
        int testingScore = calculateSectionScore(QuestionModel.SectionType.TESTING_REVIEW);
        int apiScore = calculateSectionScore(QuestionModel.SectionType.API_USAGE);
        int totalScore = designScore + implementationScore + testingScore + apiScore;

        showLoadingOverlay("Preparing your report...");

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            Intent intent = new Intent(QuestionActivity.this, ResultActivity.class);
            intent.putExtra("designScore", designScore);
            intent.putExtra("implementationScore", implementationScore);
            intent.putExtra("testingScore", testingScore);
            intent.putExtra("apiScore", apiScore);
            intent.putExtra("totalScore", totalScore);

            startActivity(intent);
            finish();
        }, 700);
    }

    private int calculateSectionScore(QuestionModel.SectionType sectionType) {
        int score = 0;

        for (QuestionModel question : questions) {
            if (question.getSectionType() == sectionType) {
                score += question.getLikertScore();
            }
        }

        return score;
    }

    private void applyStatusBarColor(int color) {
        Window window = getWindow();
        window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
        window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
        window.setStatusBarColor(color);
    }

    private void animateQuestionChange(Runnable updateContent) {
        int fadeOutDuration = 140;
        int fadeInDuration = 240;
        float moveDistance = 18f;

        questionView.animate()
                .alpha(0f)
                .translationY(-moveDistance)
                .setDuration(fadeOutDuration)
                .setInterpolator(new AccelerateDecelerateInterpolator())
                .start();

        counterView.animate()
                .alpha(0f)
                .translationY(-moveDistance)
                .setDuration(fadeOutDuration)
                .setInterpolator(new AccelerateDecelerateInterpolator())
                .start();

        answer1.animate().alpha(0f).translationY(12f).setDuration(fadeOutDuration).start();
        answer2.animate().alpha(0f).translationY(12f).setDuration(fadeOutDuration).start();
        answer3.animate().alpha(0f).translationY(12f).setDuration(fadeOutDuration).start();
        answer4.animate().alpha(0f).translationY(12f).setDuration(fadeOutDuration).start();
        answer5.animate().alpha(0f).translationY(12f).setDuration(fadeOutDuration).withEndAction(() -> {

            updateContent.run();

            // Reset start state before fade-in
            questionView.setAlpha(0f);
            questionView.setTranslationY(20f);

            counterView.setAlpha(0f);
            counterView.setTranslationY(20f);

            Button[] buttons = {answer1, answer2, answer3, answer4, answer5};
            for (Button button : buttons) {
                button.setAlpha(0f);
                button.setTranslationY(24f);
            }

            questionView.animate()
                    .alpha(1f)
                    .translationY(0f)
                    .setDuration(fadeInDuration)
                    .setInterpolator(new AccelerateDecelerateInterpolator())
                    .start();

            counterView.animate()
                    .alpha(1f)
                    .translationY(0f)
                    .setDuration(fadeInDuration)
                    .setInterpolator(new AccelerateDecelerateInterpolator())
                    .start();

            // Staggered option animation
            animateOption(answer1, 0, fadeInDuration);
            animateOption(answer2, 40, fadeInDuration);
            animateOption(answer3, 80, fadeInDuration);
            animateOption(answer4, 120, fadeInDuration);
            animateOption(answer5, 160, fadeInDuration);

        }).start();
    }

    private void animateOption(Button button, long delay, int duration) {
        if (button == null) return;

        button.animate()
                .alpha(1f)
                .translationY(0f)
                .setStartDelay(delay)
                .setDuration(duration)
                .setInterpolator(new AccelerateDecelerateInterpolator())
                .start();
    }
}
