package com.example.brightkids;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ChatBotActivity extends AppCompatActivity {

    EditText userMessage;
    Button sendBtn;
    TextView chatText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chatbot);

        userMessage = findViewById(R.id.userMessage);
        sendBtn = findViewById(R.id.sendBtn);
        chatText = findViewById(R.id.chatText);

        chatText.setText(
                "Hello! I am the Bright Kid Assistant.\n" +
                        "I can help you use the app, understand evaluations, and write report notes.\n\n" +
                        "Try asking:\n" +
                        "- How do I evaluate a student?\n" +
                        "- How do I generate a report?\n" +
                        "- What is Academic Evaluation?\n" +
                        "- The child is weak in writing.\n\n"
        );

        sendBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String msg = userMessage.getText().toString().trim();

                if (msg.isEmpty()) {
                    Toast.makeText(ChatBotActivity.this, "Please write your question first", Toast.LENGTH_SHORT).show();
                    return;
                }

                String reply = getBotReply(msg);

                chatText.append("Teacher: " + msg + "\n");
                chatText.append("Assistant: " + reply + "\n\n");

                userMessage.setText("");
            }
        });
    }

    private String getBotReply(String msg) {
        msg = msg.toLowerCase();

        if (msg.contains("hello") || msg.contains("hi") || msg.contains("hey")) {
            return "Hello! How can I help you with Bright Kid today?";
        }

        if (msg.contains("what is this app") || msg.contains("app idea") || msg.contains("bright kid")) {
            return "Bright Kid is a child assessment app that helps teachers evaluate students in academic, hearing, visual, and motor skills.";
        }

        if (msg.contains("how to use") || msg.contains("guide") || msg.contains("steps")) {
            return "To use the app: 1) Login as a teacher. 2) Choose a class. 3) Choose a student. 4) Select an evaluation type. 5) Fill the tasks and ratings. 6) Save each evaluation. 7) Generate the final report.";
        }

        if (msg.contains("login") || msg.contains("sign in") || msg.contains("email") || msg.contains("password")) {
            return "On the login screen, enter the teacher email and password, then press Login to open the class selection page.";
        }

        if (msg.contains("class") || msg.contains("choose class")) {
            return "After login, choose the class you want. The app will open the student list for that class.";
        }

        if (msg.contains("student") || msg.contains("choose student") || msg.contains("students list")) {
            return "In the student screen, select the student you want to evaluate. Each student has a name, age, image, and notes.";
        }

        if (msg.contains("evaluation type") || msg.contains("types") || msg.contains("evaluate")) {
            return "The app has four evaluation types: Academic Evaluation, Hearing Evaluation, Visual Evaluation, and Motor Evaluation.";
        }

        if (msg.contains("save") || msg.contains("saved")) {
            return "After completing one evaluation form, press Save Evaluation. The app will return to the evaluation type page so you can complete the remaining evaluations.";
        }

        if (msg.contains("report") || msg.contains("final report") || msg.contains("generate report")) {
            return "To generate the final report, complete and save all four evaluations first, then press Generate Final Report.";
        }

        if (msg.contains("score") || msg.contains("rating") || msg.contains("marks")) {
            return "Each evaluation uses checkboxes and rating bars. The app calculates the score automatically and adds it to the final report.";
        }

        if (msg.contains("academic") || msg.contains("writing") || msg.contains("letters") || msg.contains("numbers") || msg.contains("math")) {
            return "Academic Evaluation checks skills such as writing the full name, recognizing letters and numbers, reading simple words, and solving simple math exercises.";
        }

        if (msg.contains("hearing") || msg.contains("listening") || msg.contains("sounds") || msg.contains("verbal")) {
            return "Hearing Evaluation checks listening skills, following verbal instructions, recognizing sounds, repeating sentences, and responding to spoken questions.";
        }

        if (msg.contains("visual") || msg.contains("colors") || msg.contains("shapes") || msg.contains("pictures")) {
            return "Visual Evaluation checks recognizing colors and shapes, identifying pictures, matching objects, finding differences, and focusing during visual activities.";
        }

        if (msg.contains("motor") || msg.contains("movement") || msg.contains("jump") || msg.contains("walk") || msg.contains("ball")) {
            return "Motor Evaluation checks movement skills such as jumping, walking on a line, using hands, catching a ball, using scissors, and building blocks.";
        }

        if (msg.contains("weak") || msg.contains("low") || msg.contains("poor") || msg.contains("problem")) {
            return "If the child has weak performance, repeat the activity in small steps, give encouragement, and practice the skill daily for a short time.";
        }

        if (msg.contains("progress") || msg.contains("improve") || msg.contains("better")) {
            return "To support progress, use simple daily activities, praise the child, and compare the current score with future evaluations.";
        }

        if (msg.contains("notes") || msg.contains("comment") || msg.contains("recommendation")) {
            return "Suggested note: The child shows gradual progress and needs continuous support in weaker skills through simple daily activities.";
        }

        if (msg.contains("help")) {
            return "I can help you with login, choosing class, choosing student, evaluation types, saving evaluations, generating reports, and improvement suggestions.";
        }

        return "I can help with app usage, evaluations, saving results, reports, and child improvement suggestions. Try asking: How do I evaluate a student?";
    }
}

