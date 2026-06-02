package com.example.counter;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    protected TextView textView;

    protected Button button;

    protected Button button2;

    protected Button button3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        textView = findViewById(R.id.counterText);

        button = findViewById(R.id.decrementBtn);

        button2 = findViewById(R.id.incrementBtn);

        button3 = findViewById(R.id.resetBtn);

        button.setOnClickListener(v -> {
            int num = Integer.parseInt(textView.getText().toString());

            if (num <= 0) {
                Toast.makeText(this, "counter can't be negative!", Toast.LENGTH_LONG).show();
            } else {
                num--;

                textView.setText(String.valueOf(num));
            }
        });

        button2.setOnClickListener(v -> {
            int num = Integer.parseInt(textView.getText().toString());

            num++;

            textView.setText(String.valueOf(num));
        });

        button3.setOnClickListener(v -> {
            textView.setText(String.valueOf(0));
        });
    }
}