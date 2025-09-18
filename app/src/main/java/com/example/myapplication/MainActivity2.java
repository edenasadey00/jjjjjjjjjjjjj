package com.example.myapplication;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import androidx.appcompat.app.AppCompatActivity;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity2 extends AppCompatActivity {
    BottomNavigationView bottomNavigation;
    Button btnLogout, btnExit;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);
        bottomNavigation = findViewById(R.id.bottom_navigation);
        btnLogout = findViewById(R.id.btnLogout);
        btnExit = findViewById(R.id.btnExit);
        bottomNavigation.setOnItemSelectedListener(new BottomNavigationView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int id = item.getItemId();
                if (id == R.id.menuHome) {
                    startActivity(new Intent(MainActivity2.this, MainActivity.class));
                    return true;
                } else if (id == R.id.menuFirst) {
                    return true;
                } else if (id == R.id.menuSecond) {
                    startActivity(new Intent(MainActivity2.this, MainActivity3.class));
                    return true;
                }
                return false;
            }
        });
        btnLogout.setOnClickListener(v -> {
            SharedPreferences prefs = getSharedPreferences("LoginPrefs", MODE_PRIVATE);
            boolean loggedOut = prefs.getBoolean("loggedOut", true);
            if (!loggedOut) {
                prefs.edit().clear().apply();
                prefs.edit().putBoolean("loggedOut", true).apply();
                Toast.makeText(MainActivity2.this, "You logged out", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(MainActivity2.this, "You're already logged out", Toast.LENGTH_SHORT).show();
            }
            startActivity(new Intent(MainActivity2.this, MainActivity3.class));
            finish();
        });
        btnExit.setOnClickListener(v -> finishAffinity());
    }
}