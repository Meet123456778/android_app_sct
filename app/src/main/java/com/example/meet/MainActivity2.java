package com.example.meet;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {
    EditText nameInput, emailInput, numberInput, dateInput;
    Button submitButton;
    TextView resultText;
    RadioButton maleRadio, femaleRadio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        nameInput = findViewById(R.id.editTextText2);
        emailInput = findViewById(R.id.editTextTextEmailAddress3);
        numberInput = findViewById(R.id.editTextNumber);
        dateInput = findViewById(R.id.editTextDate);
        submitButton = findViewById(R.id.button3);
        resultText = findViewById(R.id.textView5);

        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = nameInput.getText().toString();
                String email = emailInput.getText().toString();
                String numberStr = numberInput.getText().toString();
                String date = dateInput.getText().toString();

                int number;
                try{
                    number = Integer.parseInt(numberStr);
                } catch (NumberFormatException e) {
                    Toast.makeText(MainActivity2.this, "Invalid number", Toast.LENGTH_SHORT).show();
                    return;
                }

                String gender;
                if (maleRadio.isChecked()) {
                    
                    gender = "Male";
                } else if (femaleRadio.isChecked()) {
                    gender = "Female";
                } else {
                    Toast.makeText(MainActivity2.this, "Please select gender", Toast.LENGTH_SHORT).show();
                    return;
                }
                resultText.setText(
                        "Name: " + name + "\nEmail: " + email + "\nNumber: " + numberStr
                );
            }
        });

    }
}