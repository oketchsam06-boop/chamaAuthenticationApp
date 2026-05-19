package com.chama.chamaauthentication;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class ContributionActivity extends AppCompatActivity {

    TextInputEditText etAmount, etType;
    Button btnSubmitContribution;
    FirebaseAuth mAuth;
    DatabaseReference mDatabase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contribution);

        mAuth = FirebaseAuth.getInstance();
        mDatabase = FirebaseDatabase.getInstance().getReference();

        etAmount = findViewById(R.id.etAmount);
        etType = findViewById(R.id.etType);
        btnSubmitContribution = findViewById(R.id.btnSubmitContribution);

        btnSubmitContribution.setOnClickListener(v -> {
            String amountStr = etAmount.getText().toString().trim();
            String type = etType.getText().toString().trim();

            if (TextUtils.isEmpty(amountStr) || TextUtils.isEmpty(type)) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            double amount = Double.parseDouble(amountStr);
            submitContribution(amount, type);
        });
    }

    private void submitContribution(double amount, String type) {
        String userId = mAuth.getCurrentUser().getUid();
        String contributionId = mDatabase.child("Contributions").push().getKey();

        String date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date());

        Map<String, Object> contribution = new HashMap<>();
        contribution.put("userId", userId);
        contribution.put("amount", amount);
        contribution.put("type", type);
        contribution.put("date", date);

        if (contributionId != null) {
            mDatabase.child("Contributions").child(contributionId).setValue(contribution)
                    .addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            // Also update user's total savings or just notify success
                            Toast.makeText(ContributionActivity.this, "Contribution Successful", Toast.LENGTH_SHORT).show();
                            finish();
                        } else {
                            Toast.makeText(ContributionActivity.this, "Failed to submit contribution", Toast.LENGTH_SHORT).show();
                        }
                    });
        }
    }
}
