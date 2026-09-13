package com.a2026_09_07;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;

public class MainActivity extends AppCompatActivity {
    private ImageView[] diceImages = new ImageView[5];
    private TextView tvRollScore;
    private TextView tvTotalScore;

    private int totalScore = 0;
    private final Random random = new Random();

    private final int[] diceDrawables = {
            R.drawable.question,
            R.drawable.k1, // upewnij się, że masz takie pliki obrazów w res/drawable
            R.drawable.k2,
            R.drawable.k3,
            R.drawable.k4,
            R.drawable.k5,
            R.drawable.k6
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        diceImages[0] = findViewById(R.id.dice1);
        diceImages[1] = findViewById(R.id.dice2);
        diceImages[2] = findViewById(R.id.dice3);
        diceImages[3] = findViewById(R.id.dice4);
        diceImages[4] = findViewById(R.id.dice5);

        tvRollScore = findViewById(R.id.tvRollScore);
        tvTotalScore = findViewById(R.id.tvTotalScore);

        Button btnRollDice = findViewById(R.id.btnRollDice);
        Button btnReset = findViewById(R.id.btnReset);
        btnRollDice.setOnClickListener(v -> rollDice());
        btnReset.setOnClickListener(v -> resetGame());
    }
    private void rollDice() {
        int[] currentRolls = new int[5];
        for (int i = 0; i < 5; i++) {
            currentRolls[i] = random.nextInt(6) + 1;
            diceImages[i].setImageResource(diceDrawables[currentRolls[i]]);
        }
        int scoreForThisRoll = calculatePoints(currentRolls);
        totalScore += scoreForThisRoll;

        tvRollScore.setText("Wynik tego losowania: " + scoreForThisRoll);
        tvTotalScore.setText("Wynik gry: " + totalScore);
    }

    private int calculatePoints(int[] rolls) {
        int[] counts = new int[7];

        for (int value : rolls) {
            counts[value]++;
        }

        int score = 0;
        for (int i = 1; i <= 6; i++) {
            if (counts[i] >= 2) {
                score += i * counts[i];
            }
        }
        return score;
    }

    private void resetGame() {
        for (ImageView diceImage : diceImages) {
            diceImage.setImageResource(diceDrawables[0]);
        }
        totalScore = 0;
        tvRollScore.setText("Wynik tego losowania: 0");
        tvTotalScore.setText("Wynik gry: 0");
    }
}