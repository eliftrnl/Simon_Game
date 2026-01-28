package com.example.simongame;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class WelcomeActivity extends AppCompatActivity {

    private TextView tvHighScore, tvTitle;
    public static final String PREFS = "simon_prefs";
    public static final String KEY_HIGHSCORE = "highscore";
    public static final String KEY_USERNAME = "username";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        tvHighScore = findViewById(R.id.tvHighScore);
        tvTitle = findViewById(R.id.tvTitle);
        Button btnStart = findViewById(R.id.btnStart);
        Button btnRules = findViewById(R.id.btnRules);

        SharedPreferences sp = getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        String username = sp.getString(KEY_USERNAME, null);

        if (username == null) {
            startActivity(new Intent(this, UsernameActivity.class));
            finish();
            return;
        }

        tvTitle.setText("Welcome, " + username + "!");
        updateHighScoreLabel();

        btnStart.setOnClickListener(v -> startActivity(new Intent(WelcomeActivity.this, GameActivity.class)));

        btnRules.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Rules")
                    .setMessage("1) Watch the color sequence.\n" +
                            "2) Tap the same sequence.\n" +
                            "3) Sequence increases each round.\n" +
                            "4) Mistake = Game over!\n" +
                            "Have fun!")
                    .setPositiveButton("OK", null)
                    .show();
        });
    }

    private void updateHighScoreLabel() {
        SharedPreferences sp = getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        int hs = sp.getInt(KEY_HIGHSCORE, 0);
        tvHighScore.setText("High Score: " + hs);
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateHighScoreLabel();
    }
}


