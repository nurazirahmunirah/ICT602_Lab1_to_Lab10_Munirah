package com.example.ict602_lab1_to_lab10_munirah.LabActivity3;

import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

@SuppressWarnings("ALL")
public class CreateBiodataActivity extends AppCompatActivity {

    DataHelper dbHelper;
    EditText textId, textName, textDob, textGender, textAddress;
    Button btnSave, btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_create_biodata);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        dbHelper = new DataHelper(this);

        textId = findViewById(R.id.editText1);
        textName = findViewById(R.id.editText2);
        textDob = findViewById(R.id.editText3);
        textGender = findViewById(R.id.editText4);
        textAddress = findViewById(R.id.editText5);
        btnSave = findViewById(R.id.button1);
        btnBack = findViewById(R.id.button2);

        btnSave.setOnClickListener(v -> {
            SQLiteDatabase db = dbHelper.getWritableDatabase();
            db.execSQL("INSERT INTO biodata(no, nama, dob, gender, address) VALUES('" +
                    textId.getText().toString() + "','" +
                    textName.getText().toString() + "','" +
                    textDob.getText().toString() + "','" +
                    textGender.getText().toString() + "','" +
                    textAddress.getText().toString() + "')");

            Toast.makeText(getApplicationContext(), "Data Successfully Added", Toast.LENGTH_SHORT).show();
            MainActivity.ma.RefreshList();
            finish();
        });

        btnBack.setOnClickListener(v -> finish());
    }
}