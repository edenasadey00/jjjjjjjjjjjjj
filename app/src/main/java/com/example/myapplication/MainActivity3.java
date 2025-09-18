package com.example.myapplication;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.annotation.NonNull;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import androidx.appcompat.app.AppCompatActivity;
import android.view.MenuItem;

public class MainActivity3 extends AppCompatActivity {
    BottomNavigationView bottomNavigation;
    EditText etUsername, etPassword;
    Button btnLogin, btnCancel;
    SharedPreferences prefs;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main3);
        bottomNavigation = findViewById(R.id.bottom_navigation);
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnCancel = findViewById(R.id.btnCancel);
        prefs = getSharedPreferences("LoginPrefs", MODE_PRIVATE);
        boolean loggedOut = prefs.getBoolean("loggedOut", true);
        if (!loggedOut) {
            startActivity(new Intent(MainActivity3.this, MainActivity2.class));
            finish();
            return;
        }
        bottomNavigation.setOnItemSelectedListener(new BottomNavigationView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int id = item.getItemId();
                if (id == R.id.menuHome) {
                    startActivity(new Intent(MainActivity3.this, MainActivity.class));
                    return true;
                } else if (id == R.id.menuFirst) {
                    startActivity(new Intent(MainActivity3.this, MainActivity2.class));
                    return true;
                } else if (id == R.id.menuSecond) {
                    return true;
                }
                return false;
            }
        });
        btnLogin.setOnClickListener(v -> {
            String user = etUsername.getText().toString().trim();
            String pass = etPassword.getText().toString().trim();

            String savedUser = prefs.getString("username", null);
            String savedPass = prefs.getString("password", null);
            boolean loggedOut1 = prefs.getBoolean("loggedOut", true);
            if (user.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Please enter username and password", Toast.LENGTH_SHORT).show();
                return;
            }
            if (savedUser == null && savedPass == null) {
                prefs.edit().putString("username", user)
                        .putString("password", pass)
                        .putBoolean("loggedOut", false)
                        .apply();
                Toast.makeText(this, "You logged in", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(MainActivity3.this, MainActivity2.class));
                finish();
            } else if (savedUser.equals(user) && savedPass.equals(pass)) {
                if (!loggedOut1) {
                    Toast.makeText(this, "You're already logged in", Toast.LENGTH_SHORT).show();
                } else {
                    prefs.edit().putBoolean("loggedOut", false).apply();
                    Toast.makeText(this, "You logged in", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(MainActivity3.this, MainActivity2.class));
                    finish();
                }
            } else {
                Toast.makeText(this, "Wrong username or password", Toast.LENGTH_SHORT).show();
            }
        });
        btnCancel.setOnClickListener(v -> {
            etUsername.setText("");
            etPassword.setText("");
        });
    }
}