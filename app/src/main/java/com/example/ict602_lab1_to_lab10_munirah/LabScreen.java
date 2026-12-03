package com.example.ict602_lab1_to_lab10_munirah;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

abstract class LabScreen extends Activity {
    LinearLayout content;

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        ScrollView scroll = new ScrollView(this);
        content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        int space = Math.round(20 * getResources().getDisplayMetrics().density);
        content.setPadding(space, space, space, space);
        scroll.addView(content);
        setContentView(scroll);
    }

    TextView text(String value, int size) {
        TextView view = new TextView(this);
        view.setText(value);
        view.setTextSize(size);
        content.addView(view);
        return view;
    }

    Button button(String label, Runnable action) {
        Button view = new Button(this);
        view.setText(label);
        view.setAllCaps(false);
        view.setOnClickListener(v -> action.run());
        content.addView(view);
        return view;
    }

    EditText input(String hint, String value) {
        EditText field = new EditText(this);
        field.setHint(hint);
        field.setSingleLine(true);
        field.setText(value);
        content.addView(field);
        return field;
    }

    void message(String value) {
        Toast.makeText(this, value, Toast.LENGTH_SHORT).show();
    }

    void go(Intent intent) {
        try {
            startActivity(intent);
        } catch (ActivityNotFoundException error) {
            message("No app can open this action.");
        }
    }
}
