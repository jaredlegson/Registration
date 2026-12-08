package com.example.registration;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class Profile extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_profile);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        Intent source = getIntent();
        String name = source.getStringExtra("name");
        String address = source.getStringExtra("address");
        String email = source.getStringExtra("email");
        String contact = source.getStringExtra("contact");
        ((TextView) findViewById(R.id.profileName)).setText(name);
        ((TextView) findViewById(R.id.profileAddress)).setText(address);
        ((TextView) findViewById(R.id.profileEmail)).setText(email);
        ((TextView) findViewById(R.id.profileContact)).setText(contact);

        findViewById(R.id.nextButton).setOnClickListener(v -> {
            Intent next = new Intent(this, Confirmation.class);
            next.putExtras(source);
            startActivity(next);
        });
    }
}