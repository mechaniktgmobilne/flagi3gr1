package com.example.flagi3gr1;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void test(View view) {
        /*Toast
                .makeText(MainActivity.this,
                        "Sprawdzenie działania aplikacji",
                        Toast.LENGTH_SHORT)
                .show();*/

        view.setVisibility(View.INVISIBLE);
    }
    public void test1(View view) {
        Toast
                .makeText(MainActivity.this,
                        "Ten kolor jest we fladze Polski",
                        Toast.LENGTH_SHORT)
                .show();

        //view.setVisibility(View.INVISIBLE);
    }
}