package com.example.brightkids;

import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class StudentActivity extends AppCompatActivity {

    LinearLayout studentsLayout;
    TextView classTitle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student);

        studentsLayout = findViewById(R.id.studentsLayout);
        classTitle = findViewById(R.id.classTitle);
        ImageView chatBtn;

        chatBtn = findViewById(R.id.chatBtn);

        chatBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(
                        StudentActivity.this,
                        ChatBotActivity.class
                );

                startActivity(intent);
            }
        });

        String className = getIntent().getStringExtra("className");

        classTitle.setText(className + " Students");

        if (className.equals("Class One")) {

            addStudent("Zeina Muhannad Ibrahim", "2019-03-12", R.drawable.g1);
            addStudent("Atallah Muhannad Ibrahim", "2019-07-25", R.drawable.b1);
            addStudent("Sedra Rabeea Ghanam", "2019-01-18", R.drawable.g2);
            addStudent("Nicola Khader Isaed", "2019-05-09", R.drawable.b2);
            addStudent("Mira kamal Ibrahim", "2019-09-30", R.drawable.g3);
            addStudent("Karam Basel Daibes", "2019-11-11", R.drawable.b3);
            addStudent("Jana Mamoun Ibrahim", "2019-04-21", R.drawable.g4);
            addStudent("Omar Ibrahim Saleh", "2019-08-14", R.drawable.b4);
            addStudent("Lina Khaled Naser", "2019-02-05", R.drawable.g5);
            addStudent("Tala Sami Hasan", "2019-12-01", R.drawable.g6);

        }else if (className.equals("Class Two")) {

            addStudent("Layan Ahmad Khalil", "2019-03-12", R.drawable.g6);
            addStudent("Yousef Omar Al-Nabulsi", "2019-07-25", R.drawable.b5);
            addStudent("Sarah Mahmoud Hasan", "2019-01-18", R.drawable.g4);
            addStudent("Adam Ali Saleh", "2019-05-09", R.drawable.b4);
            addStudent("Mira Nasser Ahmad", "2019-09-30", R.drawable.g2);
            addStudent("Karam Mohammad Ali", "2019-11-11", R.drawable.b3);
            addStudent("Jana Khaled Hasan", "2019-04-21", R.drawable.g3);
            addStudent("Omar Ahmad Saleh", "2019-08-14", R.drawable.b1);
            addStudent("Lina Mahmoud Naser", "2019-02-05", R.drawable.g2);
            addStudent("Tala Sami Hasan", "2019-12-01", R.drawable.g1);


        }else if (className.equals("Class Three")) {

            addStudent("Victoria Mamoun Ibrahim", "2019-03-12", R.drawable.g3);
            addStudent("Yousef Noman Isaed", "2019-07-25", R.drawable.b4);
            addStudent("Sarah Osamma Habeb", "2019-01-18", R.drawable.g4);
            addStudent("Adam Ali Saleh", "2019-05-09", R.drawable.b1);
            addStudent("Aseel Khader Idrahim", "2019-09-30", R.drawable.g3);
            addStudent("Karam Mohammad Ali", "2019-11-11", R.drawable.b2);
            addStudent("Rose Rami Smerat", "2019-04-21", R.drawable.g4);
            addStudent("George Malek Daibes", "2019-08-14", R.drawable.b5);
            addStudent("Lina Muhannad Naser", "2019-02-05", R.drawable.g1);
            addStudent("Tolay Sami Hasan", "2019-12-01", R.drawable.g2);

        }
    }

    private void addStudent(String name, String birthDate, int imageRes) {

        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setPadding(20,20,20,20);

        LinearLayout.LayoutParams rowParams =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT);

        rowParams.setMargins(0,0,0,20);
        row.setLayoutParams(rowParams);

        ImageView image = new ImageView(this);
        image.setImageResource(imageRes);

        LinearLayout.LayoutParams imgParams =
                new LinearLayout.LayoutParams(120,120);

        image.setLayoutParams(imgParams);

        LinearLayout info = new LinearLayout(this);
        info.setOrientation(LinearLayout.VERTICAL);
        info.setPadding(20,0,0,0);

        TextView nameText = new TextView(this);
        nameText.setText(name);
        nameText.setTextSize(18);

        TextView birthText = new TextView(this);
        birthText.setText("Birth Date: " + birthDate);
        birthText.setTextSize(15);

        info.addView(nameText);
        info.addView(birthText);

        row.addView(image);
        row.addView(info);

        row.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(
                        StudentActivity.this,
                        EvaluationTypeActivity.class);

                intent.putExtra("studentName", name);
                intent.putExtra("birthDate", birthDate);

                startActivity(intent);
            }
        });

        studentsLayout.addView(row);
    }
}