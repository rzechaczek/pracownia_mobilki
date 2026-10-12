package com.example.2026_09_28;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {

    private EditText etNewItem;
    private Button btnAdd;
    private ListView listViewNotes;
    private ArrayList<String> notesList;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        etNewItem = findViewById(R.id.etNewItem);
        btnAdd = findViewById(R.id.btnAdd);
        listViewNotes = findViewById(R.id.listViewNotes);

        String[] initialNotes = {
                "Zakupy: chleb, masło ser",
                "Do zrobienia: obiad, umyć podłogi",
                "Weekend: kino, spacer z psem"
        };

        notesList = new ArrayList<>(Arrays.asList(initialNotes));
        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                notesList
        );
        listViewNotes.setAdapter(adapter);
        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String newItemText = etNewItem.getText().toString();
                notesList.add(newItemText);
                adapter.notifyDataSetChanged();
                etNewItem.setText("");
            }
        });
    }
}