package com.example.czerwiec2023zp2;

import android.os.Bundle;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView txtRozmiar;
    TextView txtCytat;
    SeekBar suwak;
    Button btnNastepny;

    String[] cytaty = {
            "Dzień dobry",
            "Good morning",
            "Buenos dias"
    };

    int numer = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtRozmiar = findViewById(R.id.txtRozmiar);
        txtCytat = findViewById(R.id.txtCytat);
        suwak = findViewById(R.id.suwak);
        btnNastepny = findViewById(R.id.btnNastepny);

        suwak.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {

            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {

                txtRozmiar.setText("Rozmiar: " + progress);
                txtCytat.setTextSize(progress);

            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });

        btnNastepny.setOnClickListener(v -> {

            numer++;

            if (numer >= cytaty.length) {
                numer = 0;
            }

            txtCytat.setText(cytaty[numer]);
        });
    }
}
