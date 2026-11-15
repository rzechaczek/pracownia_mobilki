package com.a2026_10_19;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private EditText etWlasciciel, etCelWizyty, etCzas;
    private ListView listViewGatunek;
    private SeekBar seekBarWiek;
    private TextView tvWiekWartosc, tvWynik;
    private Button btnOk;
    private String wybranyGatunek = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        etWlasciciel = findViewById(R.id.etWlasciciel);
        etCelWizyty = findViewById(R.id.etCelWizyty);
        etCzas = findViewById(R.id.etCzas);
        listViewGatunek = findViewById(R.id.listViewGatunek);
        seekBarWiek = findViewById(R.id.seekBarWiek);
        tvWiekWartosc = findViewById(R.id.tvWiekWartosc);
        tvWynik = findViewById(R.id.tvWynik);
        btnOk = findViewById(R.id.btnOk);
        String[] gatunki = {"Pies", "Kot", "Świnka morska"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_activated_1,
                gatunki
        );
        listViewGatunek.setAdapter(adapter);
        listViewGatunek.setChoiceMode(ListView.CHOICE_MODE_SINGLE);
        listViewGatunek.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                wybranyGatunek = (String) parent.getItemAtPosition(position);
                switch (wybranyGatunek) {
                    case "Pies":
                        seekBarWiek.setMax(18);
                        break;
                    case "Kot":
                        seekBarWiek.setMax(20);
                        break;
                    case "Świnka morska":
                        seekBarWiek.setMax(9);
                        break;
                }
                if (seekBarWiek.getProgress() > seekBarWiek.getMax()) {
                    seekBarWiek.setProgress(seekBarWiek.getMax());
                }
            }
        });
        seekBarWiek.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                tvWiekWartosc.setText(String.valueOf(progress));
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });

        btnOk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String wlasciciel = etWlasciciel.getText().toString().trim();
                String wiek = tvWiekWartosc.getText().toString();
                String cel = etCelWizyty.getText().toString().trim();
                String czas = etCzas.getText().toString().trim();
                if (wybranyGatunek.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Wybierz gatunek zwierzęcia z listy!", Toast.LENGTH_SHORT).show();
                    return;
                }
                String podsumowanie = wlasciciel + ", " + wybranyGatunek + ", " + wiek + ", " + cel + ", " + czas;
                tvWynik.setText(podsumowanie);
            }
        });
    }
}