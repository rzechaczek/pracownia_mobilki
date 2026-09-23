package com.example.a2026_09_21;

import android.os.Bundle;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private final String[] quotes = {"Dzień dobry", "Good morning", "Buenos dias"};

    private int currentQuoteIndex = 0;
    private TextView textViewSizeLabel;
    private TextView textViewQuote;
    private SeekBar seekBarFontSize;
    private Button buttonNextQuote;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initializeViews();

        updateQuoteText();
        updateFontSize(seekBarFontSize.getProgress());

        setupSeekBarListener();

        setupButtonListener();
    }

    private void initializeViews() {
        textViewSizeLabel = findViewById(R.id.textViewSizeLabel);
        textViewQuote = findViewById(R.id.textViewQuote);
        seekBarFontSize = findViewById(R.id.seekBarFontSize);
        buttonNextQuote = findViewById(R.id.buttonNextQuote);
    }

    private void setupSeekBarListener() {
        seekBarFontSize.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                updateFontSize(progress);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });
    }

    private void setupButtonListener() {
        buttonNextQuote.setOnClickListener(v -> {
            currentQuoteIndex = (currentQuoteIndex + 1) % quotes.length;
            updateQuoteText();
        });
    }

    private void updateFontSize(int newSize) {
        textViewSizeLabel.setText("Rozmiar: " + newSize);
        textViewQuote.setTextSize((float) newSize);
    }

    private void updateQuoteText() {
        textViewQuote.setText(quotes[currentQuoteIndex]);
    }
}