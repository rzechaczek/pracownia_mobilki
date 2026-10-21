package com.example.a2026_10_05;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private int likeCount = 0;
    private TextView tvLikes;
    private Button btnLike;
    private Button btnDelete;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        tvLikes = findViewById(R.id.tvLikes);
        btnLike = findViewById(R.id.btnLike);
        btnDelete = findViewById(R.id.btnDelete);
        btnLike.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                incrementLikes();
            }
        });
        btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                decrementLikes();
            }
        });
    }
    private void incrementLikes() {
        likeCount++;
        updateLikesDisplay();
    }
    private void decrementLikes() {
        if (likeCount > 0) {
            likeCount--;
        }
        updateLikesDisplay();
    }
    private void updateLikesDisplay() {
        tvLikes.setText(likeCount + " polubień");
    }
}