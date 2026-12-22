package com.example.gitconflictdemocyper;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextView tvStatus = findViewById(R.id.tvStatus);
        Button btnConfirm = findViewById(R.id.btnConfirm);
        Button btnCancel = findViewById(R.id.btnCancel);

        btnConfirm.setOnClickListener(v -> {
            tvStatus.setText(R.string.status_confirmed);
            Toast.makeText(MainActivity.this, R.string.status_confirmed, Toast.LENGTH_SHORT).show();
        });

        btnCancel.setOnClickListener(v -> {
            tvStatus.setText(R.string.status_cancelled);
            Toast.makeText(MainActivity.this, R.string.status_cancelled, Toast.LENGTH_SHORT).show();
        });
    }
}
