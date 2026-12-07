package zsk.edu.a2026_11_16_;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private EditText poleImie;
    private EditText poleNazwisko;
    private Spinner listaStanowisko;
    private EditText poleIleZnakow;
    private CheckBox wyborWielkieLitery;
    private CheckBox wyborCyfry;
    private CheckBox wyborZnakiSpecjalne;
    private Button przyciskGeneruj;
    private Button przyciskZatwierdz;

    private String wygenerowaneHaslo = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        setTitle("Dodaj pracownika 00000000000");

        poleImie = findViewById(R.id.poleImie);
        poleNazwisko = findViewById(R.id.poleNazwisko);
        listaStanowisko = findViewById(R.id.listaStanowisko);
        poleIleZnakow = findViewById(R.id.poleIleZnakow);
        wyborWielkieLitery = findViewById(R.id.wyborWielkieLitery);
        wyborCyfry = findViewById(R.id.wyborCyfry);
        wyborZnakiSpecjalne = findViewById(R.id.wyborZnakiSpecjalne);
        przyciskGeneruj = findViewById(R.id.przyciskGeneruj);
        przyciskZatwierdz = findViewById(R.id.przyciskZatwierdz);

        String[] stanowiska = {"Kierownik", "Starszy programista", "Młodszy programista", "Tester"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                stanowiska
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        listaStanowisko.setAdapter(adapter);

        przyciskGeneruj.setOnClickListener(v -> generujHaslo());
        przyciskZatwierdz.setOnClickListener(v -> zatwierdzDane());
    }

    private void generujHaslo() {
        String maleLitery = "abcdefghijklmnopqrstuvwxyz";
        String wielkieLitery = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String cyfry = "0123456789";
        String znakiSpecjalne = "!@#$%^&*()_+-=";

        int dlugosc = Integer.parseInt(poleIleZnakow.getText().toString());
        Random losowanie = new Random();
        char[] znakiHasla = new char[dlugosc];

        for (int i = 0; i < dlugosc; i++) {
            znakiHasla[i] = maleLitery.charAt(losowanie.nextInt(maleLitery.length()));
        }

        if (wyborWielkieLitery.isChecked()) {
            znakiHasla[0] = wielkieLitery.charAt(losowanie.nextInt(wielkieLitery.length()));
        }

        if (wyborCyfry.isChecked()) {
            znakiHasla[1] = cyfry.charAt(losowanie.nextInt(cyfry.length()));
        }

        if (wyborZnakiSpecjalne.isChecked()) {
            znakiHasla[2] = znakiSpecjalne.charAt(losowanie.nextInt(znakiSpecjalne.length()));
        }

        wygenerowaneHaslo = new String(znakiHasla);

        pokazKomunikat(wygenerowaneHaslo);
    }

    private void zatwierdzDane() {
        String imie = poleImie.getText().toString();
        String nazwisko = poleNazwisko.getText().toString();
        String stanowisko = listaStanowisko.getSelectedItem().toString();

        String tresc = "Dane pracownika: " + imie + " " + nazwisko + " " + stanowisko
                + "\nHasło: " + wygenerowaneHaslo;

        pokazKomunikat(tresc);
    }

    private void pokazKomunikat(String tresc) {
        new AlertDialog.Builder(this)
                .setMessage(tresc)
                .setPositiveButton("OK", null)
                .show();
    }
}