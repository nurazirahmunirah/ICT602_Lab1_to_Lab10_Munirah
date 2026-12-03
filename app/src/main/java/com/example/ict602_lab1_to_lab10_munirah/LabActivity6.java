package com.example.ict602_lab1_to_lab10_munirah;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Calendar;

public class LabActivity6 extends AppCompatActivity {

    private MediaPlayer mediaPlayer;
    private static final int NOTIFICATION_PERMISSION_CODE = 101;
    private static final int ALARM_REQUEST_CODE = 102;

    private TextView textAlarmPrompt;
    private Button buttonstartSetDialog;
    private Button button;
    private EditText message;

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

        textAlarmPrompt = findViewById(R.id.alarmprompt);
        buttonstartSetDialog = findViewById(R.id.startSetDialog);
        message = findViewById(R.id.editText);
        button = findViewById(R.id.button);

        requestNotificationPermission();

        buttonstartSetDialog.setOnClickListener(v -> {
            textAlarmPrompt.setText("");
            openTimePickerDialog(false);
        });

        button.setOnClickListener(this::noti);
    }

    private void requestNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(
                        this,
                        new String[]{Manifest.permission.POST_NOTIFICATIONS},
                        NOTIFICATION_PERMISSION_CODE
                );
            }
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }

    public void noti(View v) {
        if (v.getId() == R.id.button) {
            notificationDialog();
            new AlertDialog.Builder(LabActivity6.this)
                    .setTitle("Exit Application?")
                    .setMessage("Click yes to exit!")
                    .setCancelable(false)
                    .setPositiveButton("Yes", (dialog, id) -> finish())
                    .setNegativeButton("No", (dialog, id) -> dialog.cancel())
                    .create()
                    .show();
        }
    }

    private void notificationDialog() {
        NotificationManager notificationManager =
                (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
        String notificationChannelId = "ICT602";

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            @SuppressLint("WrongConstant")
            NotificationChannel notificationChannel = new NotificationChannel(
                    notificationChannelId,
                    "My Notifications",
                    NotificationManager.IMPORTANCE_HIGH
            );
            notificationChannel.setDescription("Sample Channel description");
            notificationChannel.enableLights(true);
            notificationChannel.setLightColor(Color.RED);
            notificationChannel.setVibrationPattern(new long[]{0, 1000, 500, 1000});
            notificationChannel.enableVibration(true);
            notificationChannel.setSound(null, null);

            if (notificationManager != null) {
                notificationManager.createNotificationChannel(notificationChannel);
            }
        }

        Intent intent = new Intent(this, AfterNotification.class);
        PendingIntent pendingIntent = PendingIntent.getActivity(
                this,
                0,
                intent,
                PendingIntent.FLAG_IMMUTABLE
        );

        NotificationCompat.Builder notificationBuilder =
                new NotificationCompat.Builder(this, notificationChannelId)
                        .setAutoCancel(true)
                        .setDefaults(Notification.DEFAULT_LIGHTS | Notification.DEFAULT_VIBRATE)
                        .setSmallIcon(R.mipmap.ic_launcher_round)
                        .setContentTitle("sample notification")
                        .setContentText("This is sample notification")
                        .setContentIntent(pendingIntent);

        if (notificationManager != null) {
            notificationManager.notify(1, notificationBuilder.build());
        }

        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        mediaPlayer = MediaPlayer.create(this, R.raw.sound);
        if (mediaPlayer != null) {
            mediaPlayer.start();
            mediaPlayer.setLooping(false);
        }
    }

    private void openTimePickerDialog(boolean is24HourView) {
        Calendar calendar = Calendar.getInstance();
        TimePickerDialog timePickerDialog = new TimePickerDialog(
                LabActivity6.this,
                timeSetListener,
                calendar.get(Calendar.HOUR_OF_DAY),
                calendar.get(Calendar.MINUTE),
                is24HourView
        );
        timePickerDialog.setTitle("Set Alarm Time");
        timePickerDialog.show();
    }

    private final TimePickerDialog.OnTimeSetListener timeSetListener = (view, hourOfDay, minute) -> {
        Calendar calNow = Calendar.getInstance();
        Calendar calSet = (Calendar) calNow.clone();

        calSet.set(Calendar.HOUR_OF_DAY, hourOfDay);
        calSet.set(Calendar.MINUTE, minute);
        calSet.set(Calendar.SECOND, 0);
        calSet.set(Calendar.MILLISECOND, 0);

        if (calSet.compareTo(calNow) <= 0) {
            calSet.add(Calendar.DATE, 1);
        }

        setAlarm(calSet);
    };

    @SuppressLint("ScheduleExactAlarm")
    private void setAlarm(Calendar targetCal) {
        String msgText = message.getText().toString();

        textAlarmPrompt.setText(
                "\n\n**************************************************\n" +
                        "Alarm is set @ " + targetCal.getTime() + "\n" +
                        "**************************************************\n" +
                        "Message: " + msgText
        );

        Intent intent = new Intent(getBaseContext(), AlarmReceiver.class);
        intent.putExtra("msg", msgText);

        PendingIntent pendingIntent = PendingIntent.getBroadcast(
                getApplicationContext(),
                ALARM_REQUEST_CODE,
                intent,
                PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT
        );

        AlarmManager alarmManager = (AlarmManager) getSystemService(Context.ALARM_SERVICE);
        if (alarmManager != null) {
            alarmManager.setExact(AlarmManager.RTC_WAKEUP, targetCal.getTimeInMillis(), pendingIntent);
        }
    }

    @Override
    protected void onDestroy() {
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
        super.onDestroy();
    }
}