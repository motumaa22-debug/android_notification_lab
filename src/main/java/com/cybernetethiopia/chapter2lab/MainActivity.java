package com.cybernetethiopia.chapter2lab;

import androidx.appcompat.app.AppCompatActivity;

import android.app.AlertDialog;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.Menu;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        int icon = R.drawable.notification_icon;        // icon from resources
        CharSequence tickerText = "Hello";              // ticker-text
        long when = System.currentTimeMillis();         // notification time
        Context context = getApplicationContext();      // application Context
        CharSequence contentTitle = "My notification";  // expanded message title
        CharSequence contentText = "Hello World!";      // expanded message text

        Intent notificationIntent = new Intent(this, Activity2.class);
        notificationIntent.putExtra("full_name","aschalew");

        int flags = PendingIntent.FLAG_UPDATE_CURRENT;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            flags |= PendingIntent.FLAG_MUTABLE;
        }

        PendingIntent pendingIntent = PendingIntent.getActivity(this, 0, notificationIntent, flags);

        // Notification Channel setup required for Android 8.0 (API 26) and above
        String channelId = "chapter2_lab_channel";
        NotificationManager notificationManager = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            CharSequence name = "Chapter 2 Lab Notifications";
            String description = "Notifications for Chapter 2 lab";
            int importance = NotificationManager.IMPORTANCE_DEFAULT;
            NotificationChannel channel = new NotificationChannel(channelId, name, importance);
            channel.setDescription(description);
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(channel);
            }
        }

        Notification.Builder builder;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            builder = new Notification.Builder(context, channelId);
        } else {
            builder = new Notification.Builder(context);
        }

        builder.setSmallIcon(icon)
                .setTicker(tickerText)
                .setWhen(when)
                .setContentTitle(contentTitle)
                .setContentText(contentText)
                .setContentIntent(pendingIntent);

        Notification notification = builder.build();
        if (notificationManager != null) {
            notificationManager.notify(R.drawable.notification_icon, notification);
        }
    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.main, menu);
        return true;
    }
@Override
@SuppressWarnings("deprecation")
public void onBackPressed() {
    /* Create the object of AlertDialog Builder class */
    AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
    // Set the message show for the Alert time
    builder.setMessage("Do you want to exit ?");
    // Set Alert Title
    builder.setTitle("Alert !");
    // Set Cancelable false for when the user clicks on the outside the Dialog Box then it will remain show
    builder.setCancelable(false);
    // Set the positive button with yes name Lambda OnClickListener method is use of DialogInterface interface.
    builder.setPositiveButton("Yes", (DialogInterface.OnClickListener) (dialog, which) -> {
    // When the user click yes button then app will close
    finish();
    });
    // Set the Negative button with No name Lambda OnClickListener method is use of DialogInterface interface.
    builder.setNegativeButton("No", (DialogInterface.OnClickListener) (dialog, which) -> {
    // If user click no then dialog box is canceled.
    dialog.cancel();
    });
    // Create the Alert dialog
    AlertDialog alertDialog = builder.create();
    // Show the Alert Dialog box
    alertDialog.show();
}

}