package com.example.animalwelfareapp;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

 class Homepage extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_homepage); // Make sure this XML file exists

        // Report Injured Animals
        Button reportButton = findViewById(R.id.btnReportAnimal);
        reportButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Homepage.this, InjuredAnimal.class);
                startActivity(intent);
            }
        });

        // Shelters & NGOs
        Button sheltersButton = findViewById(R.id.btnShelters);
        sheltersButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Homepage.this, ShelterActivity.class);
                startActivity(intent);
            }
        });

        // Adoption
        Button adoptionButton = findViewById(R.id.btnAdoption);
        adoptionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Homepage.this, AdoptionActivity.class);
                startActivity(intent);
            }
        });

        // Educational Content
        Button educationButton = findViewById(R.id.btnEducation);
        educationButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Homepage.this, EducationActivity.class);
                startActivity(intent);
            }
        });

        // Emergency Contact
        Button emergencyButton = findViewById(R.id.btnEmergency);
        emergencyButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Homepage.this, EmergencyActivity.class);
                startActivity(intent);
            }
        });
    }
}
