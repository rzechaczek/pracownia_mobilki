package zsk.edu.a2026_11_23;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private RadioButton radioPocztowka;
    private RadioButton radioList;
    private RadioButton radioPaczka;
    private Button przyciskSprawdz;
    private TextView etykietaCena;
    private EditText poleKod;
    private Button przyciskZatwierdz;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        setTitle("Nadaj Przesyłkę, PESEL: 00000000000");

        radioPocztowka = findViewById(R.id.radioPocztowka);
        radioList = findViewById(R.id.radioList);
        radioPaczka = findViewById(R.id.radioPaczka);
        przyciskSprawdz = findViewById(R.id.przyciskSprawdz);
        etykietaCena = findViewById(R.id.etykietaCena);
        poleKod = findViewById(R.id.poleKod);
        przyciskZatwierdz = findViewById(R.id.przyciskZatwierdz);

        przyciskSprawdz.setOnClickListener(v -> sprawdzCene());
        przyciskZatwierdz.setOnClickListener(v -> zatwierdzPrzesylke());
    }

    private void sprawdzCene() {
        if (radioPocztowka.isChecked()) {
            etykietaCena.setText("Cena: 1 zł");
        } else if (radioList.isChecked()) {
            etykietaCena.setText("Cena: 1,5 zł");
        } else if (radioPaczka.isChecked()) {
            etykietaCena.setText("Cena: 10 zł");
        }
    }

    private void zatwierdzPrzesylke() {
        String kod = poleKod.getText().toString();

        if (kod.length() != 5) {
            pokazKomunikat("Nieprawidłowa liczba cyfr w kodzie pocztowym");
            return;
        }

        for (int i = 0; i < kod.length(); i++) {
            if (!Character.isDigit(kod.charAt(i))) {
                pokazKomunikat("Kod pocztowy powinien się składać z samych cyfr");
                return;
            }
        }
        pokazKomunikat("Dane przesyłki zostały wprowadzone");
    }
    private void pokazKomunikat(String tresc) {
        new AlertDialog.Builder(this)
                .setMessage(tresc)
                .setPositiveButton("OK", null)
                .show();
    }
}