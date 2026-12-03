package com.example.ict602_lab1_to_lab10_munirah;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class LabActivity7 extends AppCompatActivity {

    private ActivityResultLauncher<String> requestPermissionLauncher;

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

        requestPermissionLauncher =
                registerForActivityResult(new ActivityResultContracts.RequestPermission(), isGranted -> {
                });
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ActivityCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED) {
                requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS);
            }
        }

        // Button references
        ImageButton btnCall = findViewById(R.id.btnCall);
        ImageButton btnMessage = findViewById(R.id.btnMessage);
        ImageButton btnWebsite = findViewById(R.id.btnWebsite);
        ImageButton btnEmail = findViewById(R.id.btnEmail);

        // Phone call action
        btnCall.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:+60355435452"));
            startActivity(intent);
        });

        // WhatsApp message action
        btnMessage.setOnClickListener(v -> {
            String phoneNumber = "+6017803421";
            String message = "Hello from my Android app!";
            try {
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse("https://wa.me/" +
                        phoneNumber.replace("+", "") + "?text=" + Uri.encode(message)));
                startActivity(intent);
            } catch (Exception e) {
                Toast.makeText(this, "WhatsApp not installed.",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // Open website action
        btnWebsite.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://fskm.uitm.edu.my/v5/index.php/en/"));
            startActivity(intent);
        });

        // Send email action
        btnEmail.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_SENDTO);
            intent.setData(Uri.parse("mailto:aihakim@uitm.edu.my"));
            intent.putExtra(Intent.EXTRA_SUBJECT, "Inquiry");
            intent.putExtra(Intent.EXTRA_TEXT, "Dear Sir/Madam,");
            startActivity(Intent.createChooser(intent, "Send Email"));
        });
    }
}