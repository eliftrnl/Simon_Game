package com.example.simongame;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class UsernameActivity extends AppCompatActivity {

    private static final String PREFS = "simon_prefs";
    private static final String KEY_LEADERBOARD = "leaderboard";

    private EditText etUsername;
    private Button btnStart;
    private RecyclerView rvLeaderboard;

    private LeaderboardAdapter adapter;
    private List<PlayerScore> leaderboardList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_username);

        etUsername = findViewById(R.id.etUsername);
        btnStart = findViewById(R.id.btnStart);
        rvLeaderboard = findViewById(R.id.rvLeaderboard);

        leaderboardList = loadLeaderboard();

        adapter = new LeaderboardAdapter(leaderboardList);
        rvLeaderboard.setLayoutManager(new LinearLayoutManager(this));
        rvLeaderboard.setAdapter(adapter);

        btnStart.setOnClickListener(v -> {
            String username = etUsername.getText().toString().trim();
            if (TextUtils.isEmpty(username)) {
                Toast.makeText(this, "Please enter your name", Toast.LENGTH_SHORT).show();
                return;
            }

            // Oyuna başla, kullanıcı adı intent ile gönderilecek
            Intent intent = new Intent(UsernameActivity.this, GameActivity.class);
            intent.putExtra("username", username);
            startActivity(intent);
            finish();
        });
    }

    // SharedPreferences'dan leaderboard'u yükle
    private List<PlayerScore> loadLeaderboard() {
        SharedPreferences sp = getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        String jsonString = sp.getString(KEY_LEADERBOARD, null);
        List<PlayerScore> list = new ArrayList<>();

        if (jsonString != null) {
            try {
                JSONArray jsonArray = new JSONArray(jsonString);
                for (int i = 0; i < jsonArray.length(); i++) {
                    JSONObject obj = jsonArray.getJSONObject(i);
                    String name = obj.getString("name");
                    int score = obj.getInt("score");
                    list.add(new PlayerScore(name, score));
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        // Skorları yüksekten düşüğe sırala
        Collections.sort(list, (p1, p2) -> Integer.compare(p2.score, p1.score));

        // En fazla 10 kişi göster
        if (list.size() > 10) {
            list = list.subList(0, 10);
        }
        return list;
    }

    // Yardımcı sınıf: oyuncu adı ve skoru
    static class PlayerScore {
        String name;
        int score;

        PlayerScore(String name, int score) {
            this.name = name;
            this.score = score;
        }
    }
}
