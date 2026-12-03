package com.example.ict602_lab1_to_lab10_munirah;

import android.app.AlertDialog;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Bundle;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class Lab3Activity extends AppCompatActivity {
    private static final String[] COLUMNS = {"no", "nama", "tgl", "jk", "alamat"};
    private static final String[] LABELS = {"No / Student ID", "Name", "Date of Birth", "Gender", "Address"};
    private DataHelper database;

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        database = new DataHelper(this);
        showRecords();
    }

    private void showRecords() {
        content.removeAllViews();
        text("Lab 3 · SQLite Biodata", 25);
        button("Add Biodata", () -> edit(-1, new String[]{MainActivity.STUDENT_ID, MainActivity.STUDENT, "", "", ""}));
        try (Cursor records = database.getReadableDatabase().query("biodata", null, null, null, null, null, "nama")) {
            if (records.getCount() == 0) text("No saved records.", 16);
            while (records.moveToNext()) {
                long no = records.getLong(records.getColumnIndexOrThrow("no"));
                String[] values = new String[COLUMNS.length];
                for (int i = 0; i < COLUMNS.length; i++) {
                    values[i] = records.getString(records.getColumnIndexOrThrow(COLUMNS[i]));
                }
                button(values[1] + " · " + values[0], () -> showRecord(no, values));
            }
        }
    }

    private void showRecord(long no, String[] values) {
        content.removeAllViews();
        text("Biodata Details", 25);
        for (int i = 0; i < LABELS.length; i++) text(LABELS[i] + ": " + values[i], 17);
        button("Edit", () -> edit(no, values));
        button("Delete", () -> new AlertDialog.Builder(this)
                .setTitle("Delete this biodata record?")
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Delete", (dialog, which) -> {
                    database.getWritableDatabase().delete("biodata", "no = ?", new String[]{Long.toString(no)});
                    showRecords();
                }).show());
        button("Back to Records", this::showRecords);
    }

    private void edit(long no, String[] values) {
        content.removeAllViews();
        text(no < 0 ? "Add Biodata" : "Edit Biodata", 25);
        EditText[] fields = new EditText[LABELS.length];
        for (int i = 0; i < fields.length; i++) fields[i] = input(LABELS[i], values[i]);
        button("Save", () -> {
            ContentValues changes = new ContentValues();
            for (int i = 0; i < fields.length; i++) {
                String value = fields[i].getText().toString().trim();
                if (i < 2 && value.isEmpty()) {
                    fields[i].setError("Required");
                    return;
                }
                changes.put(COLUMNS[i], value);
            }
            SQLiteDatabase db = database.getWritableDatabase();
            boolean saved = no < 0 ? db.insert("biodata", null, changes) != -1
                    : db.update("biodata", changes, "no = ?", new String[]{Long.toString(no)}) == 1;
            if (saved) showRecords();
            else message("Could not save the record.");
        });
        button("Cancel", this::showRecords);
    }

    @Override protected void onDestroy() {
        database.close();
        super.onDestroy();
    }

    private static final class DataHelper extends SQLiteOpenHelper {
        DataHelper(Context context) {
            super(context, "biodatadiri.db", null, 1);
        }

        @Override public void onCreate(SQLiteDatabase db) {
            db.execSQL("CREATE TABLE biodata (no INTEGER PRIMARY KEY, nama TEXT NOT NULL, "
                    + "tgl TEXT, jk TEXT, alamat TEXT)");
        }

        @Override public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
            throw new IllegalStateException("No migration for this database version");
        }
    }
}