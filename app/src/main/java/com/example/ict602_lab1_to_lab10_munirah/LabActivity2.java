package com.example.ict602_lab1_to_lab10_munirah;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.ict602_lab1_to_lab10_munirah.LabActivity2.MyListAdapter;
import com.example.ict602_lab1_to_lab10_munirah.LabActivity2.NewActivity;

public class LabActivity2 extends AppCompatActivity {

    Button newpage;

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

        newpage = findViewById(R.id.button2);
        newpage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(LabActivity2.this, Lab2bMainActivity.class);
                startActivity(intent);
            }
        });
    }

    public void openActivity(View view) {
        Intent intent = new Intent(getApplicationContext(), NewActivity.class);
        startActivity(intent);
    }
}

class Lab2bMainActivity extends AppCompatActivity {

    ListView listView;
    String[] title = {"Github App", "Gmail App", "PlayStore App", "Yahoo", "Drive"};
    String[] subTitle = {
            "Download Github App",
            "Download Gmail App",
            "Download PlayStore App",
            "Download Yahoo",
            "Download GoogleDrive"
    };
    Integer[] imageID = {
            R.drawable.github,
            R.drawable.gmail,
            R.drawable.play,
            R.drawable.yahoo,
            R.drawable.google
    };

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

        listView = findViewById(R.id.listview_id);
        MyListAdapter adapter = new MyListAdapter(Lab2bMainActivity.this, title, subTitle, imageID);
        listView.setAdapter(adapter);
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Intent intent = new Intent(Lab2bMainActivity.this, NewActivity.class);
                intent.putExtra("title", title[position]);
                intent.putExtra("subTitle", subTitle[position]);
                intent.putExtra("image", imageID[position]);
                startActivity(intent);
            }
        });
    }
}