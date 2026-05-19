package com.chama.chamaauthentication;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;
import java.util.Map;

public class register extends AppCompatActivity {
    TextInputEditText txtfname, txtlname, txtemail, txtpassword, txtconfirmpassword;
    Button btncreate, btnbacklogin;
    FirebaseAuth mAuth;
    DatabaseReference mDatabase;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);

        mAuth = FirebaseAuth.getInstance();
        mDatabase = FirebaseDatabase.getInstance().getReference();

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        txtfname = findViewById(R.id.txtfname);
        txtlname = findViewById(R.id.txtlname);
        txtemail = findViewById(R.id.txtemail);
        txtpassword = findViewById(R.id.txtpassword);
        txtconfirmpassword = findViewById(R.id.txtconfirmpassword);
        btncreate = findViewById(R.id.btncreate);
        btnbacklogin = findViewById(R.id.btnbacklogin);

        btnbacklogin.setOnClickListener(v -> finish());

        btncreate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String fname = txtfname.getText().toString().trim();
                String lname = txtlname.getText().toString().trim();
                String email = txtemail.getText().toString().trim();
                String password = txtpassword.getText().toString().trim();
                String confirmpassword = txtconfirmpassword.getText().toString().trim();

                if (TextUtils.isEmpty(fname) || TextUtils.isEmpty(lname) || TextUtils.isEmpty(email) || 
                    TextUtils.isEmpty(password) || TextUtils.isEmpty(confirmpassword)) {
                    Toast.makeText(register.this, "All fields are required", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (!password.equals(confirmpassword)) {
                    Toast.makeText(register.this, "Passwords do not match", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (password.length() < 6) {
                    Toast.makeText(register.this, "Password must be at least 6 characters", Toast.LENGTH_SHORT).show();
                    return;
                }

                registerUser(fname, lname, email, password);
            }
        });
    }

    private void registerUser(String fname, String lname, String email, String password) {
        mAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, task -> {
                    if (task.isSuccessful()) {
                        String userId = mAuth.getCurrentUser().getUid();
                        // By default, new users are "Member"
                        saveUserToDatabase(userId, fname, lname, email, "Member");
                    } else {
                        Toast.makeText(register.this, "Registration Failed: " + task.getException().getMessage(),
                                Toast.LENGTH_LONG).show();
                    }
                });
    }

    private void saveUserToDatabase(String userId, String fname, String lname, String email, String role) {
        Map<String, Object> user = new HashMap<>();
        user.put("firstName", fname);
        user.put("lastName", lname);
        user.put("email", email);
        user.put("role", role);

        mDatabase.child("Users").child(userId).setValue(user)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        Toast.makeText(register.this, "Registration Successful", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(register.this, MemberDashboard.class));
                        finish();
                    } else {
                        Toast.makeText(register.this, "Failed to save user info", Toast.LENGTH_SHORT).show();
                    }
                });
    }
}
