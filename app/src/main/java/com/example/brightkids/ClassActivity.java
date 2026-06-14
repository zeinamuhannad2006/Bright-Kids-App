package com.example.brightkids;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import android.view.View;

public class ClassActivity extends AppCompatActivity {

    TextView welcomeText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_class);
        ImageView chatBtn;

        chatBtn = findViewById(R.id.chatBtn);

        chatBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(
                        ClassActivity.this,
                        ChatBotActivity.class
                );

                startActivity(intent);
            }
        });

        welcomeText = findViewById(R.id.welcomeText);
        String email = getIntent().getStringExtra("email");
        String name = "Teacher";

        if (email != null && email.contains("@")) {
            name = email.substring(0, email.indexOf("@"));
        }

        name = name.substring(0,1).toUpperCase() + name.substring(1);

        welcomeText.setText("Welcome " + name);

        findViewById(R.id.class1).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openStudents("Class One");
            }
        });

        findViewById(R.id.class2).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openStudents("Class Two");
            }
        });

        findViewById(R.id.class3).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openStudents("Class Three");
            }
        });}

    private void openStudents(String className) {

        Intent intent = new Intent(this, StudentActivity.class);

        intent.putExtra("className", className);

        startActivity(intent);
    }
}