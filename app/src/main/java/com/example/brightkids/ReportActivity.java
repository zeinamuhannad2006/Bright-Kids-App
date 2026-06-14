package com.example.brightkids;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ReportActivity extends AppCompatActivity {

    TextView report;

    Button saveReportBtn;
    Button shareReportBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report);

        report = findViewById(R.id.report);

        saveReportBtn = findViewById(R.id.saveReportBtn);
        shareReportBtn = findViewById(R.id.shareReportBtn);
        ImageView chatBtn;

        chatBtn = findViewById(R.id.chatBtn);

        chatBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(
                        ReportActivity.this,
                        ChatBotActivity.class
                );

                startActivity(intent);
            }
        });

        String studentName = getIntent().getStringExtra("studentName");

        int academicScore = getIntent().getIntExtra("academicScore", 0);
        int hearingScore = getIntent().getIntExtra("hearingScore", 0);
        int visualScore = getIntent().getIntExtra("visualScore", 0);
        int motorScore = getIntent().getIntExtra("motorScore", 0);

        int finalScore = getIntent().getIntExtra("finalScore", 0);

        String status;
        String notes;

        if (finalScore >= 350) {

            status = "The child is showing excellent progress.";

            notes = "Continue using interactive activities and gradually increase task difficulty.";

        } else if (finalScore >= 220) {

            status = "The child is doing well but needs follow-up.";

            notes = "Focus on weaker skills and repeat activities weekly.";

        } else {

            status = "The child needs more support.";

            notes = "Create a simple improvement plan and encourage daily practice.";
        }

        final String finalReport =

                "Student Name: " + studentName + "\n\n" +

                        "Academic Score: " + academicScore + " / 120\n" +
                        "Hearing Score: " + hearingScore + " / 120\n" +
                        "Visual Score: " + visualScore + " / 120\n" +
                        "Motor Score: " + motorScore + " / 120\n\n" +

                        "Final Score: " + finalScore + " / 480\n\n" +

                        "Status:\n" + status + "\n\n" +

                        "Notes:\n" + notes;

        report.setText(finalReport);







        saveReportBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Toast.makeText(
                        ReportActivity.this,
                        "Report Saved Successfully",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });



        shareReportBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent shareIntent = new Intent(Intent.ACTION_SEND);

                shareIntent.setType("text/plain");

                shareIntent.putExtra(
                        Intent.EXTRA_TEXT,
                        finalReport
                );

                startActivity(
                        Intent.createChooser(
                                shareIntent,
                                "Share Report"
                        )
                );
            }
        });
    }
}