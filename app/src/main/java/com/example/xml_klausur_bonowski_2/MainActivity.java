package com.example.xml_klausur_bonowski_2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;


public class MainActivity extends AppCompatActivity implements View.OnClickListener{

    // 1. Javaobjekt anlegen
    Button anmeldeBtn, fbBtn, tBtn, regBtn;
    EditText editText1, editText2;
    TextView passForgot, passForgot2, accCreate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Javaobjekte mit dem XML-Elementen verknüpfen
        anmeldeBtn = findViewById(R.id.anmeldeBtn);
        anmeldeBtn.setOnClickListener(this);
        fbBtn = findViewById(R.id.fbBtn);
        fbBtn.setOnClickListener(this);
        tBtn = findViewById(R.id.tBtn);
        tBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // todo hier geht es weiter
            }
        });
        regBtn = findViewById(R.id.regBtn);
        regBtn.setOnClickListener(this);
        // Eingabefelder
        editText1 = findViewById(R.id.editText1);
        editText2 = findViewById(R.id.editText2);
        passForgot = findViewById(R.id.passForgot);
        passForgot.setOnClickListener(this);
        passForgot2 = findViewById(R.id.passForgot2);
        passForgot2.setOnClickListener(this);
        accCreate = findViewById(R.id.accCreate);
        accCreate.setOnClickListener(this);
    }
    @Override
    public void onClick(View view) {
        // Wenn Anmelden Button geklickt worden ist
        if (view.getId() == anmeldeBtn.getId()) {
            Toast.makeText(getApplicationContext(), "Anmelden gecklickt", Toast.LENGTH_LONG).show();
        } else if (view.getId() == fbBtn.getId()) {
            Toast.makeText(getApplicationContext(), "Facebook gecklickt", Toast.LENGTH_LONG).show();
        } else if (view.getId() == tBtn.getId()) {
            Toast.makeText(getApplicationContext(), "Twitter gecklickt", Toast.LENGTH_LONG).show();
        } else if (view.getId() == regBtn.getId()) {
            Toast.makeText(getApplicationContext(), "Registrieren gecklickt", Toast.LENGTH_LONG).show();
        } else if (view.getId() == passForgot.getId()) {
            Toast.makeText(getApplicationContext(), "Passwort vergessen gecklickt", Toast.LENGTH_LONG).show();
        } else if (view.getId() == passForgot2.getId()) {
            Toast.makeText(getApplicationContext(), "Passwort vergessen gecklickt", Toast.LENGTH_LONG).show();
        } else if (view.getId() == accCreate.getId()) {
            Toast.makeText(getApplicationContext(), "Account anlegen gecklickt", Toast.LENGTH_LONG).show();
        }
    }
}