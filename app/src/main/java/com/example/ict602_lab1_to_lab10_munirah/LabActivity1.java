package com.example.ict602_lab1_to_lab10_munirah;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class LabActivity1 extends AppCompatActivity {

        TextView tvMessage;
        Button submitButton;
        EditText etName;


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

        tvMessage = (TextView) findViewById(R.id.textView5);
        submitButton = (Button) findViewById(R.id.button4);
        etName = (EditText) findViewById(R.id.editText);
    }

        public void displayText(View view) {


        String text = etName.getText().toString();




        tvMessage.setText("WELCOME " + text);

        Toast toast = Toast.makeText(this, "WELCOME ", Toast.LENGTH_SHORT);
        toast.show();
    }
    }