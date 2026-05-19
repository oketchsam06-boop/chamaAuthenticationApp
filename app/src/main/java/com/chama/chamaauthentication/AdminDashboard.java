package com.chama.chamaauthentication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

public class AdminDashboard extends AppCompatActivity {

    Button btnLogoutAdmin;
    FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        mAuth = FirebaseAuth.getInstance();
        btnLogoutAdmin = findViewById(R.id.btnLogoutAdmin);

        btnLogoutAdmin.setOnClickListener(v -> {
            mAuth.signOut();
            startActivity(new Intent(AdminDashboard.this, MainActivity.class));
            finish();
        });
    }
}
