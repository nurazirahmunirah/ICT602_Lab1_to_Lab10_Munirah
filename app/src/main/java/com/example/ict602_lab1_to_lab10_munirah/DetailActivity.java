package com.example.ict602_lab1_to_lab10_munirah;

import static android.content.Intent.getIntent;

import android.os.Bundle;

public class DetailActivity extends LabScreen {
    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        text(getIntent().getStringExtra("title"), 25);
        text(getIntent().getStringExtra("summary"), 18);
        button("Back", this::finish);
    }
}
