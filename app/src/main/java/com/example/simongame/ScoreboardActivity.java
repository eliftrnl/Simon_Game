package com.example.simongame;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ScoreboardActivity extends AppCompatActivity {

    public static final String PREFS = "simon_prefs";
    public static final String KEY_LEADERBOARD = "leaderboard";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scoreboard);

        int score = getIntent().getIntExtra("score", 0);
        String username = getIntent().getStringExtra("username");

        TextView tvFinalScore = findViewById(R.id.tvFinalScore);
        Button btnPlayAgain = findViewById(R.id.btnPlayAgain);
        Button btnBackHome = findViewById(R.id.btnBackHome);

        tvFinalScore.setText("Score: " + score);

        // Skor ve kullanıcı adını kaydet
        int highScore = addOrUpdatePlayerScore(username, score);
        TextView tvHighScore = findViewById(R.id.tvHighScore);
        tvHighScore.setText("High Score: " + highScore);

        btnPlayAgain.setOnClickListener(v -> {
            Intent intent = new Intent(this, GameActivity.class);
            intent.putExtra("username", username); // Kullanıcı adını tekrar gönder
            startActivity(intent);
            finish();
        });

        btnBackHome.setOnClickListener(v -> {
            startActivity(new Intent(this, UsernameActivity.class));
            finish();
        });
    }

    // Skorları günceller, kaydeder ve oyuncunun en yüksek skorunu döner
    private int addOrUpdatePlayerScore(String username, int score) {
        if (username == null) return score;
        int best = score;

        SharedPreferences sp = getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        String jsonString = sp.getString(KEY_LEADERBOARD, null);
        List<PlayerScore> list = new ArrayList<>();

        if (jsonString != null) {
            try {
                JSONArray jsonArray = new JSONArray(jsonString);
                for (int i = 0; i < jsonArray.length(); i++) {
                    JSONObject obj = jsonArray.getJSONObject(i);
                    String name = obj.getString("name");
                    int sc = obj.getInt("score");
                    list.add(new PlayerScore(name, sc));
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }

        boolean found = false;
        for (PlayerScore ps : list) {
            if (ps.name.equals(username)) {
                if (score > ps.score) {
                    ps.score = score; // Sadece yüksekse güncelle
                }
                best = ps.score;
                found = true;
                break;
            }
        }
        if (!found) {
            list.add(new PlayerScore(username, score));
        }

        Collections.sort(list, (p1, p2) -> Integer.compare(p2.score, p1.score));
        if (list.size() > 10) {
            list = list.subList(0, 10);
        }

        JSONArray jsonArray = new JSONArray();
        for (PlayerScore ps : list) {
            JSONObject obj = new JSONObject();
            try {
                obj.put("name", ps.name);
                obj.put("score", ps.score);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        sp.edit().putString(KEY_LEADERBOARD, jsonArray.toString()).apply();
        return best;
    }

    static class PlayerScore {
        String name;
        int score;

        PlayerScore(String name, int score) {
            this.name = name;
            this.score = score;
        }
    }
}



