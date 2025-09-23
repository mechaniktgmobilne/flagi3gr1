package com.example.flagi3gr1;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    private TextView textViewPolecenie;
    private int licznikPrzyciskow = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textViewPolecenie = findViewById(R.id.textViewPolecenie);

    }

    public void test(View view) {
        /*Toast
                .makeText(MainActivity.this,
                        "Sprawdzenie działania aplikacji",
                        Toast.LENGTH_SHORT)
                .show();*/

        view.setVisibility(View.INVISIBLE);
        licznikPrzyciskow++;
        if(licznikPrzyciskow == 4){
            textViewPolecenie.setText("Brawo to jest flaga Polski.");
        }
    }
    public void test1(View view) {
        Toast
                .makeText(MainActivity.this,
                        R.string.komunikat,
                        Toast.LENGTH_SHORT)
                .show();

        //view.setVisibility(View.INVISIBLE);
    }
}