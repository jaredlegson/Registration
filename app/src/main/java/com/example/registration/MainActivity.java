package com.example.registration;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        findViewById(R.id.nextButton).setOnClickListener(v -> {
            String name = value(R.id.fullName);
            String address = value(R.id.address);
            String email = value(R.id.email);
            String contact = value(R.id.contact);
            String password = value(R.id.password);
            String confirmation = value(R.id.confirmPassword);
            if (name.isEmpty() || address.isEmpty() || email.isEmpty() || contact.isEmpty()
                    || password.isEmpty() || confirmation.isEmpty()) {
                Toast.makeText(this, "Please complete all fields.", Toast.LENGTH_SHORT).show();
                return;
            }
            if (!password.equals(confirmation)) {
                Toast.makeText(this, "Passwords do not match.", Toast.LENGTH_SHORT).show();
                return;
            }
            Intent intent = new Intent(this, Profile.class);
            intent.putExtra("name", name);
            intent.putExtra("address", address);
            intent.putExtra("email", email);
            intent.putExtra("contact", contact);
            startActivity(intent);
        });
    }

    private String value(int id) {
        return ((EditText) findViewById(id)).getText().toString().trim();
    }
}