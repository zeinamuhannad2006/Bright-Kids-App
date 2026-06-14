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

public class LoginActivity extends AppCompatActivity {

    EditText emailEditText, passwordEditText;
    Button loginButton, registerButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        emailEditText = findViewById(R.id.email);
        passwordEditText = findViewById(R.id.password);
        loginButton = findViewById(R.id.loginBtn);
        registerButton = findViewById(R.id.registerBtn);
        ImageView chatBtn;

        chatBtn = findViewById(R.id.chatBtn);

        chatBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(
                        LoginActivity.this,
                        ChatBotActivity.class
                );

                startActivity(intent);
            }
        });

        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String email = emailEditText.getText().toString().trim();
                String password = passwordEditText.getText().toString().trim();

                if (email.isEmpty() || password.isEmpty()) {

                    Toast.makeText(
                            LoginActivity.this,
                            "Please enter email and password",
                            Toast.LENGTH_SHORT
                    ).show();

                } else {

                    SharedPreferences sp =
                            getSharedPreferences("users", MODE_PRIVATE);

                    String savedEmail = sp.getString("email", "");
                    String savedPassword = sp.getString("password", "");

                    if (email.equals(savedEmail) && password.equals(savedPassword)) {

                        Intent intent = new Intent(
                                LoginActivity.this,
                                ClassActivity.class
                        );

                        intent.putExtra("email", email);
                        startActivity(intent);

                    } else {

                        Toast.makeText(
                                LoginActivity.this,
                                "No account found",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                }
            }
        });

        registerButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent i = new Intent(
                        LoginActivity.this,
                        RegisterActivity.class
                );

                startActivity(i);
            }
        });
    }
}