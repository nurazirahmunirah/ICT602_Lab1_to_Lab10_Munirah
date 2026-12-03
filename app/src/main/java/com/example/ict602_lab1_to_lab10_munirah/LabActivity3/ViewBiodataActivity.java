package com.example.ict602_lab1_to_lab10_munirah.LabActivity3;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

@SuppressWarnings("ALL")
public class ViewBiodataActivity extends AppCompatActivity {
    protected Cursor cursor;
    DataHelper dbHelper;
    TextView textId, textName, textDob, textGender, textAddress;
    Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_view_biodata);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        dbHelper = new DataHelper(this);

        textId = findViewById(R.id.textView1);
        textName = findViewById(R.id.textView2);
        textDob = findViewById(R.id.textView3);
        textGender = findViewById(R.id.textView4);
        textAddress = findViewById(R.id.textView5);
        btnBack = findViewById(R.id.button1);

        SQLiteDatabase db = dbHelper.getReadableDatabase();
        cursor = db.rawQuery(
                "SELECT * FROM biodata WHERE nama = '" +
                        getIntent().getStringExtra("name") + "'", null);

        if (cursor.moveToFirst()) {
            textId.setText(cursor.getString(0));
            textName.setText(cursor.getString(1));
            textDob.setText(cursor.getString(2));
            textGender.setText(cursor.getString(3));
            textAddress.setText(cursor.getString(4));
        }

        cursor.close();

        btnBack.setOnClickListener(v -> finish());
    }
}