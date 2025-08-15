package com.v2v.tictactoe;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText playerOneEditText, playerTwoEditText;
    private Button startGameButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        playerOneEditText = findViewById(R.id.playerOneEditText);
        playerTwoEditText = findViewById(R.id.playerTwoEdittext);
        startGameButton = findViewById(R.id.startGameButton);

        startGameButton.setOnClickListener(v -> {
            String playerOne = playerOneEditText.getText().toString().trim();
            String playerTwo = playerTwoEditText.getText().toString().trim();

            Intent intent = new Intent(MainActivity.this, GameActivity.class);
            intent.putExtra("PLAYER_ONE", playerOne);
            intent.putExtra("PLAYER_TWO", playerTwo);
            startActivity(intent);
        });
    }
}