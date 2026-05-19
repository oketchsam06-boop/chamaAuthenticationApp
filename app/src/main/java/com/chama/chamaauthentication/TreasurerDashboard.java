package com.chama.chamaauthentication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

public class TreasurerDashboard extends AppCompatActivity {

    Button btnLogoutTreasurer;
    FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_treasurer_dashboard);

        mAuth = FirebaseAuth.getInstance();
        btnLogoutTreasurer = findViewById(R.id.btnLogoutTreasurer);

        btnLogoutTreasurer.setOnClickListener(v -> {
            mAuth.signOut();
            startActivity(new Intent(TreasurerDashboard.this, MainActivity.class));
            finish();
        });
    }
}
