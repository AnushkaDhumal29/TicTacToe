package com.v2v.tictactoe;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class GameActivity extends AppCompatActivity {

    private Button[][] buttons = new Button[3][3];
    private boolean playerOneTurn = true;
    private int roundCount;

    private String playerOneName = "Player 1";
    private String playerTwoName = "Player 2";

    private TextView playerOneNameText;
    private TextView playerTwoNameText;
    private LinearLayout playerOneLayout;
    private LinearLayout playerTwoLayout;

    private Drawable boxActive;
    private Drawable boxInactive;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        // Get player names from intent if passed
        Intent intent = getIntent();
        playerOneName = intent.getStringExtra("PLAYER_ONE") != null ? intent.getStringExtra("PLAYER_ONE") : playerOneName;
        playerTwoName = intent.getStringExtra("PLAYER_TWO") != null ? intent.getStringExtra("PLAYER_TWO") : playerTwoName;

        playerOneNameText = findViewById(R.id.playerOneNameText);
        playerTwoNameText = findViewById(R.id.playerTwoNameText);
        playerOneLayout = findViewById(R.id.playerOneLayout);
        playerTwoLayout = findViewById(R.id.playerTwoLayout);

        Button buttonRestart = findViewById(R.id.buttonRestart);
        buttonRestart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetGame();
            }
        });


        playerOneNameText.setText(playerOneName);
        playerTwoNameText.setText(playerTwoName);

        boxActive = ContextCompat.getDrawable(this, R.drawable.player_one_box);
        boxInactive = ContextCompat.getDrawable(this, R.drawable.player_two_box_dim);

        setPlayerTurnHighlight();

        GridLayout gameBoard = findViewById(R.id.gameBoard);

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                int index = i * 3 + j;
                Button btn = (Button) gameBoard.getChildAt(index);
                buttons[i][j] = btn;

                btn.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if (!((Button) v).getText().toString().equals("")) {
                            return;
                        }

                        if (playerOneTurn) {
                            ((Button) v).setText("X");
                            ((Button) v).setTextColor(ContextCompat.getColor(GameActivity.this, R.color.pink));
                        } else {
                            ((Button) v).setText("O");
                            ((Button) v).setTextColor(ContextCompat.getColor(GameActivity.this, R.color.yellow));
                        }

                        roundCount++;

                        if (checkForWin()) {
                            if (playerOneTurn) {
                                displayWinner(playerOneNameText);
                            } else {
                                displayWinner(playerTwoNameText);
                            }
                            disableBoard();
                        } else if (roundCount == 9) {
                            playerOneNameText.setText("Draw!");
                            playerTwoNameText.setText("Draw!");
                        } else {
                            playerOneTurn = !playerOneTurn;
                            setPlayerTurnHighlight();
                        }
                    }
                });
            }
        }
    }

    private void displayWinner(TextView playerNameTextView) {
        playerNameTextView.setText("Winner!");
    }

    private void disableBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j].setEnabled(false);
            }
        }
    }

    private boolean checkForWin() {
        String[][] field = new String[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                field[i][j] = buttons[i][j].getText().toString();
            }
        }

        for (int i = 0; i < 3; i++) {
            if (field[i][0].equals(field[i][1]) &&
                    field[i][0].equals(field[i][2]) &&
                    !field[i][0].equals("")) {
                return true;
            }
        }

        for (int i = 0; i < 3; i++) {
            if (field[0][i].equals(field[1][i]) &&
                    field[0][i].equals(field[2][i]) &&
                    !field[0][i].equals("")) {
                return true;
            }
        }

        if (field[0][0].equals(field[1][1]) &&
                field[0][0].equals(field[2][2]) &&
                !field[0][0].equals("")) {
            return true;
        }

        if (field[0][2].equals(field[1][1]) &&
                field[0][2].equals(field[2][0]) &&
                !field[0][2].equals("")) {
            return true;
        }

        return false;
    }

    private void setPlayerTurnHighlight() {
        if (playerOneTurn) {
            playerOneLayout.setBackground(boxActive);
            playerTwoLayout.setBackground(boxInactive);
        } else {
            playerTwoLayout.setBackground(boxActive);
            playerOneLayout.setBackground(boxInactive);
        }
    }

    private void resetGame() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j].setText("");
                buttons[i][j].setEnabled(true);
            }
        }

        roundCount = 0;
        playerOneTurn = true;

        playerOneNameText.setText(playerOneName);
        playerTwoNameText.setText(playerTwoName);
        setPlayerTurnHighlight();
    }

}