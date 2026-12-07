package com.cybernetethiopia.chapter2lab;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

public class Activity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_2);
        Intent intent = getIntent();
        String fullname = intent.getStringExtra("full_name");
        if (fullname == null) {
            fullname = "No name";
        }
        Toast.makeText(getApplicationContext(), fullname, Toast.LENGTH_LONG).show();
    }
}