package com.example.questionanwerapp;

import android.content.Intent;
import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import com.scwang.wave.MultiWaveHeader;

public class MainActivity extends AppCompatActivity {

    private MultiWaveHeader waveHeader;
    private Button startButton;
    private Button statsButton;
    private ImageView loadingImage;
    private AnimationDrawable loadingAnimation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        setupWaveHeader();
        setupClickListeners();
    }

    private void initViews() {
        waveHeader = findViewById(R.id.waveHeader);
        startButton = findViewById(R.id.btn_main_start);
        statsButton = findViewById(R.id.btn_main_stat);
        loadingImage = findViewById(R.id.main_progressBar);

        if (loadingImage != null) {
            loadingImage.setVisibility(View.GONE);

            if (loadingImage.getDrawable() instanceof AnimationDrawable) {
                loadingAnimation = (AnimationDrawable) loadingImage.getDrawable();
            }
        }
    }

    private void setupWaveHeader() {
        if (waveHeader == null) return;

        waveHeader.setColorAlpha(0.5f);
        waveHeader.setVelocity(5f);
        waveHeader.setProgress(1f);
        waveHeader.setGradientAngle(45);
        waveHeader.setWaveHeight(50);
    }

    private void setupClickListeners() {
        startButton.setOnClickListener(v -> openQuestionnaire());
        statsButton.setOnClickListener(v -> openStatsScreen());
    }

    private void openQuestionnaire() {
        showLoading(true);
        startActivity(new Intent(MainActivity.this, QuestionActivity.class));
    }

    private void openStatsScreen() {
//        startActivity(new Intent(MainActivity.this, StatsActivity.class));
    }

    private void showLoading(boolean show) {
        if (loadingImage == null) return;

        loadingImage.setVisibility(show ? View.VISIBLE : View.GONE);

        if (loadingAnimation != null) {
            if (show) {
                loadingAnimation.start();
            } else {
                loadingAnimation.stop();
            }
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        showLoading(false);
    }
}
