package com.example.ict602_lab1_to_lab10_munirah;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    public static final String STUDENT_ID = "2024289438";
    public static final String STUDENT = "Nurazirah Munirah Binti Ebrahim";

    private LinearLayout layout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(30, 30, 30, 30);

        TextView title = new TextView(this);
        title.setText("ICT602 Mobile Technology and Development");
        title.setTextSize(24);
        layout.addView(title);

        addButton("Lab 1", LabActivity1.class);

        addChoiceButton("Lab 2",
                "lab2_demo", lab2_demo.class,
                "lab2b_demo", lab2b_demo.class);

        addButton("Lab 3", lab3_munirah.class);
        addButton("Lab 4", LabActivity4.class);
        addButton("Lab 5", Lab5.class);

        addChoiceButton("Lab 6",
                "Lab6_Munirah", Lab6_Munirah.class,
                "Lab6_Munirah2", Lab6_Munirah2.class);

        addChoiceButton("Lab 7",
                "Lab7a_Munirah", Lab7a_Munirah.class,
                "Lab7b_Munirah", Lab7b_Munirah.class);

        addChoiceButton("Lab 8",
                "Lab8a_Munirah", Lab8a_Munirah.class,
                "Lab8b_Munirah", Lab8b_Munirah.class);

        addChoiceButton("Lab 9",
                "Lab9a_Munirah", Lab9a_Munirah.class,
                "Lab9b_Munirah", Lab9b_Munirah.class);

        addChoiceButton("Lab 10",
                "Lab10a_Munirah", Lab10a_Munirah.class,
                "Lab10b_Munirah", Lab10b_Munirah.class);

        setContentView(layout);
    }

    private void addButton(String name, Class<?> activity) {
        Button button = new Button(this);
        button.setText(name);

        button.setOnClickListener(v -> {
            startActivity(new Intent(this, activity));
        });

        layout.addView(button);
    }

    private void addChoiceButton(String title,
                                 String option1, Class<?> activity1,
                                 String option2, Class<?> activity2) {

        Button button = new Button(this);
        button.setText(title);

        button.setOnClickListener(v -> {
            String[] options = {option1, option2};

            new AlertDialog.Builder(this)
                    .setTitle(title)
                    .setItems(options, (dialog, which) -> {
                        if (which == 0) {
                            startActivity(new Intent(this, activity1));
                        } else {
                            startActivity(new Intent(this, activity2));
                        }
                    })
                    .show();
        });

        layout.addView(button);
    }
}