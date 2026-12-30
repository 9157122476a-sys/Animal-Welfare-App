package com.example.animalwelfareapp;


import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import org.maplibre.android.maps.MapView;
import org.maplibre.android.maps.MapboxMap;
import org.maplibre.android.maps.OnMapReadyCallback;
import org.maplibre.android.maps.Style;

public class MapsActivity extends AppCompatActivity {
    private MapView mapView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_map);  // Ensure this is the correct XML layout

        mapView = findViewById(R.id.mapView);
        mapView.onCreate(savedInstanceState);
        mapView.getMapAsync(new OnMapReadyCallback() {
            @Override
            public void onMapReady(MapboxMap mapboxMap) {
                // Load OpenStreetMap tiles
                mapboxMap.setStyle("https://demotiles.maplibre.org/style.json");
            }
        });
    }

    @Override
    public void onStart() { super.onStart(); mapView.onStart(); }
    @Override
    public void onResume() { super.onResume(); mapView.onResume(); }
    @Override
    public void onPause() { super.onPause(); mapView.onPause(); }
    @Override
    public void onStop() { super.onStop(); mapView.onStop(); }
    @Override
    public void onDestroy() { super.onDestroy(); mapView.onDestroy(); }
    @Override
    public void onLowMemory() { super.onLowMemory(); mapView.onLowMemory(); }
}
