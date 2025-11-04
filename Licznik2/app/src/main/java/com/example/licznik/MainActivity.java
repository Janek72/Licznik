package com.example.licznik;

import androidx.appcompat.app.AppCompatActivity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    TextView textViewCounter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textViewCounter = findViewById(R.id.textViewCounter);

        SharedPreferences prefs = getSharedPreferences("licznik", MODE_PRIVATE);
        int count = prefs.getInt("start_count", 0);

        count++;
        textViewCounter.setText("Aplikacja została uruchomiona " + count + " razy.");

        SharedPreferences.Editor editor = prefs.edit();
        editor.putInt("start_count", count);
        editor.apply();
    }
}
