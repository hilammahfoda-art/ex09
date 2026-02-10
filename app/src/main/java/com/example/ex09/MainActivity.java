package com.example.ex09;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;


import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText eTNumText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        eTNumText = findViewById(R.id.eTNumText);
    }
    public void clicked (View view){
        String input = eTNumText.getText().toString();
        if (!input.isEmpty()){
            int num = Integer.parseInt(input);
            Button btn = (Button) view;
            if (num % 7 == 0) {
                btn.setText("BOOM!");
            }else {
                btn.setText(String.valueOf(num));
            }
            eTNumText.setText();
        }


    }
}