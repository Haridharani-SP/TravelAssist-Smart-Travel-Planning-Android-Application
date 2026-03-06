package com.example.travelassist.activities;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Geocoder;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import com.example.travelassist.R;

import org.osmdroid.config.Configuration;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.Marker;

import java.io.IOException;
import java.util.List;
import java.util.Locale;

public class TripPlannerActivity extends AppCompatActivity {

    EditText destinationInput;
    Button btnShowMap, btnSaveTrip;
    MapView mapView;

    double lat = 0;
    double lon = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Configuration.getInstance().load(this,
                getSharedPreferences("osm", MODE_PRIVATE));

        setContentView(R.layout.activity_trip_planner);

        destinationInput = findViewById(R.id.destinationInput);
        btnShowMap = findViewById(R.id.btnShowMap);
        btnSaveTrip = findViewById(R.id.btnSaveTrip);
        mapView = findViewById(R.id.mapView);

        mapView.setMultiTouchControls(true);

        requestNotificationPermission();

        btnShowMap.setOnClickListener(v -> searchLocation());

        // ⭐ UPDATED → OPEN TRIP DETAILS PAGE
        btnSaveTrip.setOnClickListener(v -> openTripDetails());
    }

    // ✅ SEARCH LOCATION USING GEOCODER
    private void searchLocation() {

        String place = destinationInput.getText().toString().trim();

        if(place.isEmpty()){
            Toast.makeText(this,"Enter Destination",Toast.LENGTH_SHORT).show();
            return;
        }

        Geocoder geocoder = new Geocoder(this, Locale.getDefault());

        try {
            List<Address> addressList = geocoder.getFromLocationName(place,1);

            if(addressList != null && !addressList.isEmpty()){

                Address address = addressList.get(0);

                lat = address.getLatitude();
                lon = address.getLongitude();

                GeoPoint point = new GeoPoint(lat, lon);

                mapView.getController().setZoom(14.0);
                mapView.getController().setCenter(point);

                Marker marker = new Marker(mapView);
                marker.setPosition(point);
                marker.setTitle(place);

                mapView.getOverlays().clear();
                mapView.getOverlays().add(marker);
                mapView.invalidate();

            }else{
                Toast.makeText(this,"Location Not Found",Toast.LENGTH_SHORT).show();
            }

        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(this,"Error finding location",Toast.LENGTH_SHORT).show();
        }
    }

    // ⭐ NEW → OPEN TRIP DETAILS PAGE
    private void openTripDetails(){

        String destination = destinationInput.getText().toString().trim();

        if(destination.isEmpty()){
            Toast.makeText(this,"Enter destination first",Toast.LENGTH_SHORT).show();
            return;
        }

        Intent intent = new Intent(this, TripDetailsActivity.class);

        // Optional → Pass destination to next screen
        intent.putExtra("destination", destination);
        intent.putExtra("lat", lat);
        intent.putExtra("lon", lon);

        startActivity(intent);
    }

    // ✅ Android 13 Notification Permission
    private void requestNotificationPermission() {
        if (Build.VERSION.SDK_INT >= 33) {
            if (ActivityCompat.checkSelfPermission(this,
                    Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED) {

                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.POST_NOTIFICATIONS},
                        101);
            }
        }
    }
}
