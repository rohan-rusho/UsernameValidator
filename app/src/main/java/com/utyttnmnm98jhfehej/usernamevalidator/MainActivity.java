package com.utyttnmnm98jhfehej.usernamevalidator;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;

public class MainActivity extends AppCompatActivity {

    private EditText editTextUsername, editTextMinLength;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextUsername = findViewById(R.id.editTextUsername);
        editTextMinLength = findViewById(R.id.editTextMinLength);
        btnCalculate = findViewById(R.id.btnCalculate);
        btnCopy = findViewById(R.id.btnCopy);
        btnShare = findViewById(R.id.btnShare);
        btnReset = findViewById(R.id.btnReset);
        resultCard = findViewById(R.id.resultCard);
        textResult = findViewById(R.id.textResult);

        resultCard.setVisibility(View.VISIBLE);
        textResult.setText("Validation will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                validateUsername();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void validateUsername() {
        String username = editTextUsername.getText().toString().trim();
        String minLengthStr = editTextMinLength.getText().toString().trim();

        if (username.isEmpty() || minLengthStr.isEmpty()) {
            Toast.makeText(this, "Enter both username and minimum length.", Toast.LENGTH_SHORT).show();
            return;
        }

        int minLength;
        try {
            minLength = Integer.parseInt(minLengthStr);
        } catch (Exception e) {
            Toast.makeText(this, "Please enter a valid minimum length.", Toast.LENGTH_SHORT).show();
            return;
        }

        StringBuilder feedback = new StringBuilder();

        boolean valid = true;
        if (username.length() < minLength) {
            feedback.append("• Username must be at least ").append(minLength).append(" characters long.\n");
            valid = false;
        }
        if (!username.matches("^[a-zA-Z0-9_]+$")) {
            feedback.append("• Only letters, numbers, and underscores allowed.\n");
            valid = false;
        }
        if (username.isEmpty()) {
            feedback.append("• Username cannot be empty.\n");
            valid = false;
        }

        if (valid) {
            resultText = "VALID username!";
        } else {
            resultText = "INVALID username.\n" + feedback.toString().trim();
        }
        textResult.setText(resultText);
        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("UsernameValidator Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextUsername.setText("");
        editTextMinLength.setText("");
        resultText = "";
        textResult.setText("Validation will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}