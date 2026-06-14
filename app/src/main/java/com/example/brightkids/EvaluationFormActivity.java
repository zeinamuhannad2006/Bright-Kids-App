package com.example.brightkids;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class EvaluationFormActivity extends AppCompatActivity {

    TextView title, task1, task2, task3, task4, task5, task6;
    CheckBox check1, check2, check3, check4, check5, check6;
    RatingBar rating1, rating2, rating3, rating4, rating5, rating6;
    Button saveBtn;

    String studentName, type;

    int academicScore, hearingScore, visualScore, motorScore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_evaluation_form);
        ImageView chatBtn;

        chatBtn = findViewById(R.id.chatBtn);

        chatBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(
                        EvaluationFormActivity.this,
                        ChatBotActivity.class
                );

                startActivity(intent);
            }
        });

        studentName = getIntent().getStringExtra("studentName");
        type = getIntent().getStringExtra("type");

        academicScore = getIntent().getIntExtra("academicScore", 0);
        hearingScore = getIntent().getIntExtra("hearingScore", 0);
        visualScore = getIntent().getIntExtra("visualScore", 0);
        motorScore = getIntent().getIntExtra("motorScore", 0);

        title = findViewById(R.id.title);

        task1 = findViewById(R.id.task1);
        task2 = findViewById(R.id.task2);
        task3 = findViewById(R.id.task3);
        task4 = findViewById(R.id.task4);
        task5 = findViewById(R.id.task5);
        task6 = findViewById(R.id.task6);

        check1 = findViewById(R.id.check1);
        check2 = findViewById(R.id.check2);
        check3 = findViewById(R.id.check3);
        check4 = findViewById(R.id.check4);
        check5 = findViewById(R.id.check5);
        check6 = findViewById(R.id.check6);

        rating1 = findViewById(R.id.rating1);
        rating2 = findViewById(R.id.rating2);
        rating3 = findViewById(R.id.rating3);
        rating4 = findViewById(R.id.rating4);
        rating5 = findViewById(R.id.rating5);
        rating6 = findViewById(R.id.rating6);

        saveBtn = findViewById(R.id.saveBtn);

        title.setText(type + "\n" + studentName);
        setTasks(type);

        saveBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                int score = calculateScore();

                if (type.equals("Academic Evaluation")) {
                    academicScore = score;
                } else if (type.equals("Hearing Evaluation")) {
                    hearingScore = score;
                } else if (type.equals("Visual Evaluation")) {
                    visualScore = score;
                } else if (type.equals("Motor Evaluation")) {
                    motorScore = score;
                }

                Toast.makeText(EvaluationFormActivity.this,
                        type + " saved successfully",
                        Toast.LENGTH_SHORT).show();

                Intent resultIntent = new Intent();

                resultIntent.putExtra("studentName", studentName);
                resultIntent.putExtra("academicScore", academicScore);
                resultIntent.putExtra("hearingScore", hearingScore);
                resultIntent.putExtra("visualScore", visualScore);
                resultIntent.putExtra("motorScore", motorScore);

                setResult(RESULT_OK, resultIntent);
                finish();
            }
        });
    }

    private int calculateScore() {
        int score = 0;

        score += rating1.getRating() * 2;
        score += rating2.getRating() * 2;
        score += rating3.getRating() * 2;
        score += rating4.getRating() * 2;
        score += rating5.getRating() * 2;
        score += rating6.getRating() * 2;

        if (check1.isChecked()) {
            score += 10;
        }

        if (check2.isChecked()) {
            score += 10;
        }

        if (check3.isChecked()) {
            score += 10;
        }

        if (check4.isChecked()) {
            score += 10;
        }

        if (check5.isChecked()) {
            score += 10;
        }

        if (check6.isChecked()) {
            score += 10;
        }

        return score;
    }

    private void setTasks(String type) {

        if (type.equals("Academic Evaluation")) {

            task1.setText("1. Write full name correctly");
            task2.setText("2. Recognize letters and numbers");
            task3.setText("3. Solve simple math exercises");
            task4.setText("4. Read simple words");
            task5.setText("5. Count numbers from 1 to 20");
            task6.setText("6. Match letters with pictures");

            check1.setText("Can read simple words");
            check2.setText("Can hold pencil correctly");
            check3.setText("Participates during activities");
            check4.setText("Can write letters clearly");
            check5.setText("Understands simple instructions");
            check6.setText("Completes academic tasks");

        } else if (type.equals("Hearing Evaluation")) {

            task1.setText("1. Follow verbal instructions");
            task2.setText("2. Recognize different sounds");
            task3.setText("3. Repeat short sentences correctly");
            task4.setText("4. Identify animal sounds");
            task5.setText("5. Answer simple spoken questions");
            task6.setText("6. Listen to a short story and respond");

            check1.setText("Responds when called");
            check2.setText("Can distinguish loud and soft sounds");
            check3.setText("Pays attention during listening");
            check4.setText("Understands spoken directions");
            check5.setText("Repeats words clearly");
            check6.setText("Can focus during story time");

        } else if (type.equals("Visual Evaluation")) {

            task1.setText("1. Recognize colors and shapes");
            task2.setText("2. Identify pictures correctly");
            task3.setText("3. Focus during visual activities");
            task4.setText("4. Match similar objects");
            task5.setText("5. Find differences between pictures");
            task6.setText("6. Sort objects by color or shape");

            check1.setText("Maintains eye contact");
            check2.setText("Can match similar objects");
            check3.setText("Recognizes visual differences");
            check4.setText("Pays attention to details");
            check5.setText("Can follow moving objects");
            check6.setText("Recognizes familiar pictures");

        } else if (type.equals("Motor Evaluation")) {

            task1.setText("1. Jump in place");
            task2.setText("2. Walk on a straight line");
            task3.setText("3. Use hands during activities");
            task4.setText("4. Throw and catch a ball");
            task5.setText("5. Use scissors safely");
            task6.setText("6. Build a tower using blocks");

            check1.setText("Can catch a ball");
            check2.setText("Maintains body balance");
            check3.setText("Moves confidently");
            check4.setText("Uses both hands together");
            check5.setText("Shows good hand coordination");
            check6.setText("Can move without assistance");
        }
    }
}