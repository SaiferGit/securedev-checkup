package com.munshi.securedevcheckup;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.scwang.wave.MultiWaveHeader;

public class MainActivity extends AppCompatActivity {

    private MultiWaveHeader waveHeader;
    private Button startButton;
    private Button statsButton;
    private View loadingOverlay;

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
        loadingOverlay = findViewById(R.id.main_loading_overlay);

        if (loadingOverlay != null) {
            loadingOverlay.setVisibility(View.GONE);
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
        startActivity(new Intent(MainActivity.this, StatsActivity.class));
    }

    private void showLoading(boolean show) {
        if (loadingOverlay == null) return;

        loadingOverlay.setVisibility(show ? View.VISIBLE : View.GONE);

        if (show) {
            loadingOverlay.setAlpha(0f);
            loadingOverlay.animate().alpha(1f).setDuration(180).start();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        showLoading(false);
    }
}
