package com.example.simongame;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GameActivity extends AppCompatActivity {

    private Button btnRed, btnGreen, btnBlue, btnYellow;
    private TextView tvScore, tvRound, tvHint;

    private final List<Integer> sequence = new ArrayList<>();
    private final List<Integer> userInput = new ArrayList<>();
    private int score = 0;
    private int round = 1;
    private boolean inputEnabled = false;

    private final Random random = new Random();
    private final Handler handler = new Handler(Looper.getMainLooper());

    private static final int RED = 0, GREEN = 1, BLUE = 2, YELLOW = 3;

    private String username; // Username will be stored here

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        // Getting the username from the intent
        username = getIntent().getStringExtra("username");

        btnRed = findViewById(R.id.btnRed);
        btnGreen = findViewById(R.id.btnGreen);
        btnBlue = findViewById(R.id.btnBlue);
        btnYellow = findViewById(R.id.btnYellow);

        tvScore = findViewById(R.id.tvScore);
        tvRound = findViewById(R.id.tvRound);
        tvHint  = findViewById(R.id.tvHint);

        setupInputButtons();
        startNewGame();
    }

    private void setupInputButtons() {
        btnRed.setOnClickListener(v -> onColorPressed(RED, btnRed, 0xFFE53935, 0xFFFFCDD2));
        btnGreen.setOnClickListener(v -> onColorPressed(GREEN, btnGreen, 0xFF43A047, 0xFFC8E6C9));
        btnBlue.setOnClickListener(v -> onColorPressed(BLUE, btnBlue, 0xFF1E88E5, 0xFFBBDEFB));
        btnYellow.setOnClickListener(v -> onColorPressed(YELLOW, btnYellow, 0xFFFDD835, 0xFFFFF59D));
    }

    private void startNewGame() {
        sequence.clear();
        userInput.clear();
        score = 0;
        round = 1;
        tvScore.setText("Score: " + score);
        tvRound.setText("Round: " + round);
        nextRound();
    }

    private void nextRound() {
        inputEnabled = false;
        userInput.clear();
        tvHint.setText("Showing sequence...");

        sequence.add(random.nextInt(4));

        long showDelay = Math.max(300, 900 - (round - 1) * 30);
        long delay = 500;
        for (int i = 0; i < sequence.size(); i++) {
            final int color = sequence.get(i);
            handler.postDelayed(() -> flashColor(color), delay);
            delay += showDelay + 200;
        }

        handler.postDelayed(() -> {
            inputEnabled = true;
            tvHint.setText("Your turn!");
        }, delay);
    }

    private void flashColor(int color) {
        Button target = getButtonByColor(color);
        if (target == null) return;

        target.animate()
                .scaleX(1.08f)
                .scaleY(1.08f)
                .alpha(0.9f)
                .setDuration(140)
                .withEndAction(() -> target.animate()
                        .scaleX(1f)
                        .scaleY(1f)
                        .alpha(1f)
                        .setDuration(160)
                        .start())
                .start();
    }

    private Button getButtonByColor(int color) {
        switch (color) {
            case RED: return btnRed;
            case GREEN: return btnGreen;
            case BLUE: return btnBlue;
            case YELLOW: return btnYellow;
            default: return null;
        }
    }

    @SuppressLint("SetTextI18n")
    private void onColorPressed(int color, Button btn, int baseColor, int brightColor) {
        if (!inputEnabled) return;

        btn.animate()
                .scaleX(1.06f)
                .scaleY(1.06f)
                .alpha(0.92f)
                .setDuration(110)
                .withEndAction(() -> btn.animate()
                        .scaleX(1f)
                        .scaleY(1f)
                        .alpha(1f)
                        .setDuration(120)
                        .start())
                .start();

        userInput.add(color);

        int idx = userInput.size() - 1;
        if (!userInput.get(idx).equals(sequence.get(idx))) {
            gameOver();
            return;
        }

        if (userInput.size() == sequence.size()) {
            score += 10;
            round += 1;
            tvScore.setText("Score: " + score);
            tvRound.setText("Round: " + round);
            inputEnabled = false;
            handler.postDelayed(this::nextRound, 700);
        }
    }

    private void gameOver() {
        inputEnabled = false;
        tvHint.setText("Wrong! Game over...");

        Intent i = new Intent(GameActivity.this, ScoreboardActivity.class);
        i.putExtra("score", score);
        i.putExtra("username", username); // Sending username as well
        startActivity(i);
        finish();
    }
}
