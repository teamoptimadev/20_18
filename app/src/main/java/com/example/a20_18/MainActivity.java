package com.example.a20_18;


import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    EditText editEntry;
    Button btnAdd;
    TextView textProgress;

    int dailyGoal = 3000;  // ml
    int totalIntake = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editEntry = findViewById(R.id.editEntry);
        btnAdd = findViewById(R.id.btnAdd);
        textProgress = findViewById(R.id.textProgress);

        btnAdd.setOnClickListener(v -> {
            String entryStr = editEntry.getText().toString().trim();

            if (entryStr.isEmpty()) {
                textProgress.setText("Enter water intake in ml.");
                return;
            }

            int intake = Integer.parseInt(entryStr);
            totalIntake += intake;

            int percent = (int)((totalIntake / (double) dailyGoal) * 100);
            if (percent > 100) percent = 100;

            textProgress.setText("Progress: " + percent + "%");

            editEntry.setText("");
        });
    }
}
