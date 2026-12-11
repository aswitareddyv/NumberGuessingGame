
package numberguessinggame;

import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class NumberGuessingGame extends JFrame {

    private int randomNumber;
    private int attempts;
    private final int MAX_ATTEMPTS = 10;

    private JTextField guessField;
    private JLabel messageLabel;
    private JLabel hintLabel;
    private JLabel attemptsLabel;
    private JLabel remainingLabel;

    private JButton guessButton;
    private JButton restartButton;

    private Random random = new Random();

    public NumberGuessingGame() {

        setTitle("Number Guessing Game");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout(15, 15));

        // Heading
        JLabel heading = new JLabel(
            "NUMBER GUESSING GAME",
            JLabel.CENTER
        );

        heading.setFont(
            new Font("Arial", Font.BOLD, 26)
        );

        heading.setForeground(Color.BLUE);

        add(heading, BorderLayout.NORTH);

        // Main panel
        JPanel centerPanel = new JPanel();

        centerPanel.setLayout(
            new GridLayout(8, 1, 10, 10)
        );

        JLabel instructionLabel = new JLabel(
            "Guess a number between 1 and 100",
            JLabel.CENTER
        );

        instructionLabel.setFont(
            new Font("Arial", Font.BOLD, 18)
        );

        JLabel inputLabel = new JLabel(
            "Enter Your Number:",
            JLabel.CENTER
        );

        guessField = new JTextField();

        guessField.setHorizontalAlignment(
            JTextField.CENTER
        );

        guessField.setFont(
            new Font("Arial", Font.BOLD, 22)
        );

        // Guess button
        guessButton = new JButton("Check Guess");

        guessButton.setBackground(Color.BLUE);
        guessButton.setForeground(Color.WHITE);

        // Result message
        messageLabel = new JLabel(
            "Start guessing!",
            JLabel.CENTER
        );

        messageLabel.setFont(
            new Font("Arial", Font.BOLD, 17)
        );

        messageLabel.setForeground(Color.BLUE);

        // Extra hints
        hintLabel = new JLabel(
            "Hints will appear here.",
            JLabel.CENTER
        );

        hintLabel.setFont(
            new Font("Arial", Font.PLAIN, 15)
        );

        // Attempts
        attemptsLabel = new JLabel(
            "Attempts Used: 0",
            JLabel.CENTER
        );

        // Remaining attempts
        remainingLabel = new JLabel(
            "Attempts Remaining: 10",
            JLabel.CENTER
        );

        centerPanel.add(instructionLabel);
        centerPanel.add(inputLabel);
        centerPanel.add(guessField);
        centerPanel.add(guessButton);
        centerPanel.add(messageLabel);
        centerPanel.add(hintLabel);
        centerPanel.add(attemptsLabel);
        centerPanel.add(remainingLabel);

        add(centerPanel, BorderLayout.CENTER);

        // Bottom panel
        JPanel bottomPanel = new JPanel();

        restartButton = new JButton("Restart Game");

        bottomPanel.add(restartButton);

        add(bottomPanel, BorderLayout.SOUTH);

        // Button actions
        guessButton.addActionListener(e -> checkGuess());

        restartButton.addActionListener(e -> restartGame());

        // Start new game
        restartGame();

        setVisible(true);
    }

    // Check the guessed number
    private void checkGuess() {

        try {

            int guess = Integer.parseInt(
                guessField.getText().trim()
            );

            // Validate input
            if (guess < 1 || guess > 100) {

                messageLabel.setText(
                    "Enter a number between 1 and 100!"
                );

                hintLabel.setText(
                    "Hint: Your number must be within the given range."
                );

                return;
            }

            attempts++;

            // Check correct answer
            if (guess == randomNumber) {

                messageLabel.setText(
                    "Congratulations! You guessed correctly!"
                );

                hintLabel.setText(
                    "You found the secret number!"
                );

                guessButton.setEnabled(false);

                guessField.setEnabled(false);

                JOptionPane.showMessageDialog(
                    this,
                    "You Won!\nSecret Number: " + randomNumber
                    + "\nAttempts Used: " + attempts
                );

            } else {

                // High or Low hint
                if (guess < randomNumber) {

                    messageLabel.setText(
                        "Too Low! Try a Higher Number."
                    );

                } else {

                    messageLabel.setText(
                        "Too High! Try a Lower Number."
                    );
                }

                // Distance-based hints
                int difference = Math.abs(
                    randomNumber - guess
                );

                String distanceHint;

                if (difference <= 5) {

                    distanceHint = "Very Close!";

                } else if (difference <= 10) {

                    distanceHint = "Close!";

                } else if (difference <= 25) {

                    distanceHint = "You are getting warmer!";

                } else {

                    distanceHint = "Far Away! Try Again.";
                }

                // Even or Odd hint
                String parityHint;

                if (randomNumber % 2 == 0) {

                    parityHint = "The secret number is EVEN.";

                } else {

                    parityHint = "The secret number is ODD.";
                }

                // Upper or lower half hint
                String rangeHint;

                if (randomNumber <= 50) {

                    rangeHint = "The number is between 1 and 50.";

                } else {

                    rangeHint = "The number is between 51 and 100.";
                }

                // Display all hints
                hintLabel.setText(
                    "<html><center>"
                    + distanceHint + "<br>"
                    + parityHint + "<br>"
                    + rangeHint
                    + "</center></html>"
                );

                // Check remaining attempts
                if (attempts >= MAX_ATTEMPTS) {

                    messageLabel.setText(
                        "Game Over! Better Luck Next Time."
                    );

                    hintLabel.setText(
                        "The correct number was: " + randomNumber
                    );

                    guessButton.setEnabled(false);

                    guessField.setEnabled(false);

                    JOptionPane.showMessageDialog(
                        this,
                        "Game Over!\nThe secret number was: "
                        + randomNumber
                    );
                }
            }

            // Update attempt details
            attemptsLabel.setText(
                "Attempts Used: " + attempts
            );

            remainingLabel.setText(
                "Attempts Remaining: "
                + (MAX_ATTEMPTS - attempts)
            );

            guessField.setText("");

            guessField.requestFocus();

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter a valid number!"
            );

            guessField.setText("");
        }
    }

    // Restart the game
    private void restartGame() {

        randomNumber = random.nextInt(100) + 1;

        attempts = 0;

        guessField.setText("");

        guessField.setEnabled(true);

        guessButton.setEnabled(true);

        messageLabel.setText("Start guessing!");

        hintLabel.setText(
            "Hints will appear here."
        );

        attemptsLabel.setText(
            "Attempts Used: 0"
        );

        remainingLabel.setText(
            "Attempts Remaining: 10"
        );

        guessField.requestFocus();
    }

    // Main method
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new NumberGuessingGame();
        });
    }
}
