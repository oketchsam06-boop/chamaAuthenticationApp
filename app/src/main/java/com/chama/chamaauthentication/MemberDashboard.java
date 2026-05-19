package com.chama.chamaauthentication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.card.MaterialCardView;
import com.google.firebase.auth.FirebaseAuth;

public class MemberDashboard extends AppCompatActivity {

    Button btnLogout;
    MaterialCardView cardContribute, cardRequestLoan, cardHistory;
    FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_member_dashboard);

        mAuth = FirebaseAuth.getInstance();
        btnLogout = findViewById(R.id.btnLogout);
        cardContribute = findViewById(R.id.cardContribute);
        cardRequestLoan = findViewById(R.id.cardRequestLoan);
        cardHistory = findViewById(R.id.cardHistory);

        cardContribute.setOnClickListener(v -> {
            // Intent to Contribution Activity
            startActivity(new Intent(MemberDashboard.this, ContributionActivity.class));
        });

        cardRequestLoan.setOnClickListener(v -> {
            Toast.makeText(this, "Loan Request Feature Coming Soon", Toast.LENGTH_SHORT).show();
        });

        cardHistory.setOnClickListener(v -> {
            Toast.makeText(this, "History Feature Coming Soon", Toast.LENGTH_SHORT).show();
        });

        btnLogout.setOnClickListener(v -> {
            mAuth.signOut();
            startActivity(new Intent(MemberDashboard.this, MainActivity.class));
            finish();
        });
    }
}
