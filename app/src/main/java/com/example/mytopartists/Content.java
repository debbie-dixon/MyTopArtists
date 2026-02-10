package com.example.mytopartists;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Content extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_content);

        Button button = findViewById(R.id.bTHContent);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Content.this, MainActivity.class);
                startActivity(intent);
            }
        });

        ImageButton button2 = findViewById(R.id.dojaBtn);
        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Content.this, DojaCat.class);
                startActivity(intent);
            }
        });

        ImageButton button3 = findViewById(R.id.oliviaBtn);
        button3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Content.this, OliviaDean.class);
                startActivity(intent);
            }
        });

        ImageButton button4 = findViewById(R.id.tateBtn);
        button4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Content.this, TateMcrae.class);
                startActivity(intent);
            }
        });

        ImageButton button5 = findViewById(R.id.rihannabtn);
        button5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Content.this, Rihanna.class);
                startActivity(intent);
            }
        });

        ImageButton button6 = findViewById(R.id.melanieBtn);
        button6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Content.this, MelanieMartinez.class);
                startActivity(intent);
            }
        });

        ImageButton button7 = findViewById(R.id.britneyBtn);
        button7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Content.this, BritneySpears.class);
                startActivity(intent);
            }
        });

        ImageButton button8 = findViewById(R.id.billieBtn);
        button8.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Content.this, BillieEilish.class);
                startActivity(intent);
            }
        });

        ImageButton button9 = findViewById(R.id.arianaBtn);
        button9.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Content.this, ArianaGrande.class);
                startActivity(intent);
            }
        });

        ImageButton button10 = findViewById(R.id.lanaBtn);
        button10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Content.this, LanaDelRay.class);
                startActivity(intent);
            }
        });

        ImageButton button11 = findViewById(R.id.cardiBtn);
        button11.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Content.this, CardiB.class);
                startActivity(intent);
            }
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}