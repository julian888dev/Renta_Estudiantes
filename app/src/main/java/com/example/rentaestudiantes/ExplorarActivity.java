package com.example.rentaestudiantes;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class ExplorarActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_explorar);

        Button btnCuarto1 = findViewById(R.id.btnCuarto1);

        btnCuarto1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ExplorarActivity.this, DetalleActivity.class);
                startActivity(intent);
            }
        });
    }
}