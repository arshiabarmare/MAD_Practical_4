package com.example.mad_practical_4;

import android.os.Bundle;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {

    ListView listview;

    String name[] = {
            "Arshia", "Ayaan", "Aisha",
            "Bhoomi", "Saniya", "Dhanashree"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listview = findViewById(R.id.listview);

        NameAdapter adapter = new NameAdapter(this, name);

        listview.setAdapter(adapter);

        listview.setOnItemClickListener((parent, view, position, id) -> {

            Snackbar.make(findViewById(R.id.main),
                    "You clicked: " + name[position],
                    Snackbar.LENGTH_SHORT).show();

        });
    }
}