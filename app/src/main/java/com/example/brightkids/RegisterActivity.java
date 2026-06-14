package com.example.brightkids;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    EditText emailEditText, passwordEditText;
    Button saveButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        emailEditText = findViewById(R.id.regEmail);
        passwordEditText = findViewById(R.id.regPassword);
        saveButton = findViewById(R.id.saveBtn);
        ImageView chatBtn;

        chatBtn = findViewById(R.id.chatBtn);

        chatBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(
                        RegisterActivity.this,
                        ChatBotActivity.class
                );

                startActivity(intent);
            }
        });

        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String email = emailEditText.getText().toString().trim();
                String password = passwordEditText.getText().toString().trim();

                if (email.isEmpty() || password.isEmpty()) {

                    Toast.makeText(
                            RegisterActivity.this,
                            "Please fill all fields",
                            Toast.LENGTH_SHORT
                    ).show();

                } else {

                    SharedPreferences sp =
                            getSharedPreferences("users", MODE_PRIVATE);

                    SharedPreferences.Editor editor = sp.edit();

                    editor.putString("email", email);
                    editor.putString("password", password);
                    editor.apply();

                    Toast.makeText(
                            RegisterActivity.this,
                            "Account created successfully",
                            Toast.LENGTH_SHORT
                    ).show();

                    finish();
                }
            }
        });
    }
}