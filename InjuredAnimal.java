package com.example.animalwelfareapp;

import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.location.Location;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.OnSuccessListener;

import java.io.IOException;

public class InjuredAnimal extends AppCompatActivity {

    private static final int REQUEST_LOCATION_PERMISSION = 1;
    private static final int PICK_IMAGE_REQUEST = 2;

    private EditText etAnimalType, etLocation, etInjuryDescription, etContact;
    private ImageView imgSelected;
    private Button btnSelectImage, btnSubmit;
    private Uri imageUri;

    private FusedLocationProviderClient fusedLocationClient;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_injured_animal);

        // Initialize UI components
        etAnimalType = findViewById(R.id.et_animal_type);
        etLocation = findViewById(R.id.et_location);
        etInjuryDescription = findViewById(R.id.et_injury_description);
        etContact = findViewById(R.id.et_contact);
        imgSelected = findViewById(R.id.img_selected);
        btnSelectImage = findViewById(R.id.btn_select_image);
        btnSubmit = findViewById(R.id.btn_submit);

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        // Get current location
        getCurrentLocation();

        // Image selection
        btnSelectImage.setOnClickListener(v -> openGallery());

        // Form submission
        btnSubmit.setOnClickListener(v -> submitForm());
    }

    // Fetch current location
    private void getCurrentLocation() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, REQUEST_LOCATION_PERMISSION);
        } else {
            fusedLocationClient.getLastLocation()
                    .addOnSuccessListener(this, new OnSuccessListener<Location>() {
                        @Override
                        public void onSuccess(Location location) {
                            if (location != null) {
                                String locText = "Lat: " + location.getLatitude() + ", Lng: " + location.getLongitude();
                                etLocation.setText(locText);
                            } else {
                                etLocation.setText("Unable to fetch location");
                            }
                        }
                    });
        }
    }

    // Open gallery to select image
    private void openGallery() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        startActivityForResult(intent, PICK_IMAGE_REQUEST);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == Activity.RESULT_OK && data != null) {
            imageUri = data.getData();
            try {
                Bitmap bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), imageUri);
                imgSelected.setImageBitmap(bitmap);
            } catch (IOException e) {
                e.printStackTrace();
                Toast.makeText(this, "Error loading image", Toast.LENGTH_SHORT).show();
            }
        }
    }

    // Handle permission request result
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQUEST_LOCATION_PERMISSION) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                getCurrentLocation();
            } else {
                Toast.makeText(this, "Location permission denied", Toast.LENGTH_SHORT).show();
            }
        }
    }

    // Handle form submission
    private void submitForm() {
        String animalType = etAnimalType.getText().toString().trim();
        String location = etLocation.getText().toString().trim();
        String injuryDescription = etInjuryDescription.getText().toString().trim();
        String contact = etContact.getText().toString().trim();

        if (animalType.isEmpty() || location.isEmpty() || injuryDescription.isEmpty() || contact.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        Toast.makeText(this, "Report submitted successfully!", Toast.LENGTH_LONG).show();
        // Here you can add code to send data to a server or database
    }
}