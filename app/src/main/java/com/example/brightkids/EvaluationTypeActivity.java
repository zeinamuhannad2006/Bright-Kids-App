package com.example.brightkids;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class EvaluationTypeActivity extends AppCompatActivity {

    String studentName;

    int academicScore = 0;
    int hearingScore = 0;
    int visualScore = 0;
    int motorScore = 0;

    TextView academicStatus, hearingStatus, visualStatus, motorStatus;
    Button finalReportBtn;

    ActivityResultLauncher<Intent> launcher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_evaluation_type);
        ImageView chatBtn;

        chatBtn = findViewById(R.id.chatBtn);

        chatBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(
                        EvaluationTypeActivity.this,
                        ChatBotActivity.class
                );

                startActivity(intent);
            }
        });

        studentName = getIntent().getStringExtra("studentName");

        academicStatus = findViewById(R.id.academicStatus);
        hearingStatus = findViewById(R.id.hearingStatus);
        visualStatus = findViewById(R.id.visualStatus);
        motorStatus = findViewById(R.id.motorStatus);
        finalReportBtn = findViewById(R.id.finalReportBtn);

        launcher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {

                    if (result.getResultCode() == RESULT_OK) {

                        Intent data = result.getData();

                        if (data != null) {
                            academicScore = data.getIntExtra("academicScore", academicScore);
                            hearingScore = data.getIntExtra("hearingScore", hearingScore);
                            visualScore = data.getIntExtra("visualScore", visualScore);
                            motorScore = data.getIntExtra("motorScore", motorScore);

                            updateStatus();
                        }
                    }
                }
        );

        updateStatus();

        findViewById(R.id.academic).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openForm("Academic Evaluation");
            }
        });

        findViewById(R.id.hearing).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openForm("Hearing Evaluation");
            }
        });

        findViewById(R.id.visual).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openForm("Visual Evaluation");
            }
        });

        findViewById(R.id.motor).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openForm("Motor Evaluation");
            }
        });

        finalReportBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (academicScore == 0 || hearingScore == 0 || visualScore == 0 || motorScore == 0) {
                    Toast.makeText(EvaluationTypeActivity.this,
                            "Please complete all evaluations first",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                int finalScore = academicScore + hearingScore + visualScore + motorScore;

                Intent intent = new Intent(EvaluationTypeActivity.this, ReportActivity.class);

                intent.putExtra("studentName", studentName);
                intent.putExtra("academicScore", academicScore);
                intent.putExtra("hearingScore", hearingScore);
                intent.putExtra("visualScore", visualScore);
                intent.putExtra("motorScore", motorScore);
                intent.putExtra("finalScore", finalScore);

                startActivity(intent);
            }
        });
    }

    private void openForm(String type) {

        Intent intent = new Intent(this, EvaluationFormActivity.class);

        intent.putExtra("studentName", studentName);
        intent.putExtra("type", type);

        intent.putExtra("academicScore", academicScore);
        intent.putExtra("hearingScore", hearingScore);
        intent.putExtra("visualScore", visualScore);
        intent.putExtra("motorScore", motorScore);

        launcher.launch(intent);
    }

    private void updateStatus() {

        if (academicScore > 0) {
            academicStatus.setText("Saved: " + academicScore + "/120");
        } else {
            academicStatus.setText("Not saved yet");
        }

        if (hearingScore > 0) {
            hearingStatus.setText("Saved: " + hearingScore + "/120");
        } else {
            hearingStatus.setText("Not saved yet");
        }

        if (visualScore > 0) {
            visualStatus.setText("Saved: " + visualScore + "/120");
        } else {
            visualStatus.setText("Not saved yet");
        }

        if (motorScore > 0) {
            motorStatus.setText("Saved: " + motorScore + "/120");
        } else {
            motorStatus.setText("Not saved yet");
        }
    }
}