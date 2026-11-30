package edu.zsk.a2026_11_02_;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private View podgladKoloru;
    private SeekBar suwakCzerwien, suwakZielen, suwakNiebieski;
    private TextView liczbaCzerwien, liczbaZielen, liczbaNiebieski;
    private Button przyciskPobierz;
    private TextView zapisanyKolor;
    private int czerwien =255;
    private int zielen = 255;
    private int niebieski = 255;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        setTitle("Wzornik kolorów RGB. Wykonał 0000000000000");

        Kolor();
        suwaki();
        Przycisk();
        podglad();
    }
    private void Kolor() {
        podgladKoloru = findViewById(R.id.podgladKoloru);
        suwakCzerwien = findViewById(R.id.suwakCzerwien);
        suwakZielen = findViewById(R.id.suwakZielen);
        suwakNiebieski = findViewById(R.id.suwakNiebieski);
        liczbaCzerwien = findViewById(R.id.liczbaCzerwien);
        liczbaZielen = findViewById(R.id.liczbaZielen);
        liczbaNiebieski = findViewById(R.id.liczbaNiebieski);
        przyciskPobierz = findViewById(R.id.przyciskPobierz);
        zapisanyKolor = findViewById(R.id.zapisanyKolor);
    }
    private void suwaki() {
        SeekBar.OnSeekBarChangeListener reakcjaSuwak = new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int wartosc, boolean odUzytkownika) {
                if (seekBar.getId() == R.id.suwakCzerwien) {
                    czerwien = wartosc;
                } else if (seekBar.getId() == R.id.suwakZielen) {
                    zielen = wartosc;
                } else if (seekBar.getId() == R.id.suwakNiebieski) {
                    niebieski = wartosc;
                }
                podglad();
            }
            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        };
        suwakCzerwien.setOnSeekBarChangeListener(reakcjaSuwak);
        suwakZielen.setOnSeekBarChangeListener(reakcjaSuwak);
        suwakNiebieski.setOnSeekBarChangeListener(reakcjaSuwak);
    }
    private void Przycisk() {
        przyciskPobierz.setOnClickListener(widok -> {
            zapisanyKolor.setBackgroundColor(Color.rgb(czerwien, zielen, niebieski));
            zapisanyKolor.setText(czerwien + ", " + zielen + ", " + niebieski);
        });
    }
    private void podglad() {
        liczbaCzerwien.setText(String.valueOf(czerwien));
        liczbaZielen.setText(String.valueOf(zielen));
        liczbaNiebieski.setText(String.valueOf(niebieski));
        podgladKoloru.setBackgroundColor(Color.rgb(czerwien, zielen, niebieski));
    }
}