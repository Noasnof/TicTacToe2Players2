package com.example.tictactoe2players;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnGame = findViewById(R.id.btnGame);
        Button btnquestion=findViewById(R.id.btnquestion);
        btnquestion.setOnClickListener(this);
        btnGame.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                   Intent i = new Intent(MainActivity.this,GameActivity.class);
                   startActivity(i);




            }
        });
    }

    @Override
    public void onClick(View v) {

        Intent i2=new Intent(MainActivity.this, AiPronptActivity.class);
        startActivity(i2);

    }
}