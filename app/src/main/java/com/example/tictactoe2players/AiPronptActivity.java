package com.example.tictactoe2players;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AiPronptActivity extends AppCompatActivity implements View.OnClickListener {

    private String word;
    private  EditText edqqueistion;
    private TextView tvquesition;
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_ai_pronpt);

           Button btnbutton= findViewById(R.id.btnbutton);
           btnbutton.setOnClickListener(this);
         edqqueistion=findViewById(R.id.edqqueistion);
        tvquesition=findViewById(R.id.tvquesition);


    }

    @Override
    public void onClick(View v) {
        word=edqqueistion.getText().toString();
        tvquesition.setText(word);
    }
}
