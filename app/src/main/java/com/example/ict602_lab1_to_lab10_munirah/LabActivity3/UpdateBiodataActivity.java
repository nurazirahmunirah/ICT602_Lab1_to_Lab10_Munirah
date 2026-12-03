package com.example.ict602_lab1_to_lab10_munirah.LabActivity3;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

@SuppressWarnings("ALL")
public class UpdateBiodataActivity extends AppCompatActivity {

    protected Cursor cursor;
    DataHelper dbHelper;
    Button buttonUpdate, buttonBack;
    EditText textName, textDob, textGender, textAddress;
    TextView textId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_update_biodata);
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

        SQLiteDatabase db = dbHelper.getReadableDatabase();
        cursor = db.rawQuery("SELECT * FROM biodata WHERE nama = '" +
                getIntent().getStringExtra("name") + "'", null);

        cursor.moveToFirst();
        if (cursor.getCount() > 0) {
            cursor.moveToPosition(0);
            textId.setText(cursor.getString(0));
            textName.setText(cursor.getString(1));
            textDob.setText(cursor.getString(2));
            textGender.setText(cursor.getString(3));
            textAddress.setText(cursor.getString(4));
        }

        buttonUpdate = findViewById(R.id.button1);
        buttonBack = findViewById(R.id.button2);

        buttonUpdate.setOnClickListener(arg0 -> {
            SQLiteDatabase db1 = dbHelper.getWritableDatabase();
            db1.execSQL("UPDATE biodata SET " +
                    "nama='" + textName.getText().toString() + "', " +
                    "dob='" + textDob.getText().toString() + "', " +
                    "gender='" + textGender.getText().toString() + "', " +
                    "address='" + textAddress.getText().toString() + "' " +
                    "WHERE no='" + textId.getText().toString() + "'");
            Toast.makeText(getApplicationContext(), "Data Successfully Updated", Toast.LENGTH_SHORT).show();
            MainActivity.ma.RefreshList();
            finish();
        });

        buttonBack.setOnClickListener(arg0 -> finish());

    }
}