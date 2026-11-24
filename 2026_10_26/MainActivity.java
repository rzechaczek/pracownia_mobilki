package com.a2026_10_26;

import android.net.Uri;
import android.os.Bundle;
import android.text.method.ScrollingMovementMethod;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class MainActivity extends AppCompatActivity {

    private EditText etKlucz;
    private EditText etTekst;
    private TextView tvWynik;

    private final ActivityResultLauncher<String> zapisPliku =
            registerForActivityResult(new ActivityResultContracts.CreateDocument("text/plain"), this::zapiszDoPliku);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content), (v, insets) -> {
            Insets paski = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(paski.left, paski.top, paski.right, paski.bottom);
            return insets;
        });

        String tytul = "Szyfrowanie. Wykonane przez  000000000000";
        setTitle(tytul);

        TextView tvTytul = findViewById(R.id.tvTytul);
        tvTytul.setText(tytul);

        etKlucz = findViewById(R.id.etKlucz);
        etTekst = findViewById(R.id.etTekst);
        tvWynik = findViewById(R.id.tvWynik);
        tvWynik.setMovementMethod(new ScrollingMovementMethod());

        Button btnSzyfruj = findViewById(R.id.btnSzyfruj);
        Button btnZapisz = findViewById(R.id.btnZapisz);

        btnSzyfruj.setOnClickListener(v -> szyfruj());
        btnZapisz.setOnClickListener(v -> otworzZapis());
    }

    private void szyfruj() {
        int klucz = pobierzKlucz(etKlucz.getText().toString().trim());
        String tekst = etTekst.getText().toString();
        tvWynik.setText(cezary(tekst, klucz));
    }

    private int pobierzKlucz(String raw) {
        if (raw.isEmpty()) {
            return 0;
        }
        try {
            return Integer.parseInt(raw);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private String cezary(String tekst, int klucz) {
        if (tekst.isEmpty()) {
            return "";
        }
        int przes = ((klucz % 26) + 26) % 26;
        StringBuilder sb = new StringBuilder(tekst.length());

        for (int i = 0; i < tekst.length(); i++) {
            char c = tekst.charAt(i);
            if (c >= 'A' && c <= 'Z') {
                sb.append((char) ('A' + (c - 'A' + przes) % 26));
            } else if (c >= 'a' && c <= 'z') {
                sb.append((char) ('a' + (c - 'a' + przes) % 26));
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    private void otworzZapis() {
        String dane = tvWynik.getText().toString();
        if (dane.isEmpty()) {
            Toast.makeText(this, "Brak zaszyfrowanego tekstu do zapisania.", Toast.LENGTH_SHORT).show();
            return;
        }
        zapisPliku.launch("szyfr.txt");
    }

    private void zapiszDoPliku(Uri uri) {
        if (uri == null) {
            return;
        }
        String dane = tvWynik.getText().toString();
        try (OutputStream out = getContentResolver().openOutputStream(uri)) {
            if (out == null) {
                Toast.makeText(this, "Błąd podczas zapisywania pliku.", Toast.LENGTH_SHORT).show();
                return;
            }
            out.write(dane.getBytes(StandardCharsets.UTF_8));
            out.flush();
            Toast.makeText(this, "Zapisano zaszyfrowany tekst do pliku.", Toast.LENGTH_SHORT).show();
        } catch (IOException e) {
            Toast.makeText(this, "Błąd podczas zapisywania pliku.", Toast.LENGTH_SHORT).show();
        }
    }
}