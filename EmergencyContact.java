package com.example.animalwelfareapp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
 class EmergencyActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_emergency_contact);

        // Find text views
        TextView number1 = findViewById(R.id.number1);
        TextView number2 = findViewById(R.id.number2);
        TextView number3 = findViewById(R.id.number3);

        // Set click listeners to open dialer
        number1.setOnClickListener(view -> dialNumber("1962"));
        number2.setOnClickListener(view -> dialNumber("70695 97575"));
        number3.setOnClickListener(view -> dialNumber("9157122476"));
    }
        TextView tvAnimalRescue = findViewById(R.id.number3);

    // Method to open the dialer with the number
    private void dialNumber(String phoneNumber) {
        Intent intent = new Intent(Intent.ACTION_DIAL);
        intent.setData(Uri.parse("tel:" + phoneNumber));
        startActivity(intent);
    }
}
