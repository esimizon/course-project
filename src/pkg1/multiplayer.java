package pkg1;
import java.util.Scanner;
public class multiplayer {

	 // 3x3 game board
	char[][] board = { {' ', '|', ' ', '|', ' '}, //The array of chars that construct the board
			   {'-', '+', '-', '+', '-'},
			   {' ', '|', ' ', '|', ' '},
			   {'-', '+', '-', '+', '-'},
			   {' ', '|', ' ', '|', ' '} };

    // Start with player X
    static char currentPlayer = 'X';


	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        boolean gameRunning = true;

	        System.out.println("=== Tic Tac Toe ===");

	        // Main game loop
	        while (gameRunning) {
	            printBoard();          // Show board
	            playerMove(scanner);   // Get move from player

	            // Check if current player won
	            if (checkWinner()) {
	                printBoard();
	                System.out.println("Player " + currentPlayer + " WINS!");
	                break;
	            }

	            // Check for tie
	            if (isBoardFull()) {
	                printBoard();
	                System.out.println("It's a tie!");
	                break;
	            }

	            switchPlayer(); // Switch turns
	        }

	        scanner.close();
	    }

	    public static void print(char[][] board) {
			for(int row = 0; row < 5; row++) { //iterating through rows
				for(int col = 0; col < 5; col++) { //iterating through columns
					System.out.print(board[row][col]); //printing out the columns
				}
				System.out.println(); //printing out a new row
			}
			
		}
		
	    // Handles player input
	    public static void playerMove(Scanner scanner) {
	        int row, col;

	        while (true) {
	            System.out.print("Player " + currentPlayer + " - Enter row (1-3): ");
	            row = scanner.nextInt() - 1;

	            System.out.print("Player " + currentPlayer + " - Enter column (1-3): ");
	            col = scanner.nextInt() - 1;

	            // Check if input is valid
	            if (row >= 0 && row < 3 && col >= 0 && col < 3) {

	                // Check if spot is empty
	                if (board[row][col] == ' ') {
	                    board[row][col] = currentPlayer;
	                    break;
	                } else {
	                    System.out.println("That spot is already taken. Try again.");
	                }

	            } else {
	                System.out.println("Invalid input. Use numbers 1-3.");
	            }
	        }
	    }

	    // Checks if current player has won
	    public static boolean checkWinner() {

	        // Check rows
	        for (int i = 0; i < 3; i++) {
	            if (board[i][0] == currentPlayer &&
	                board[i][1] == currentPlayer &&
	                board[i][2] == currentPlayer) {
	                return true;
	            }
	        }

	        // Check columns
	        for (int i = 0; i < 3; i++) {
	            if (board[0][i] == currentPlayer &&
	                board[1][i] == currentPlayer &&
	                board[2][i] == currentPlayer) {
	                return true;
	            }
	        }

	        // Check diagonals
	        if (board[0][0] == currentPlayer &&
	            board[1][1] == currentPlayer &&
	            board[2][2] == currentPlayer) {
	            return true;
	        }

	        if (board[0][2] == currentPlayer &&
	            board[1][1] == currentPlayer &&
	            board[2][0] == currentPlayer) {
	            return true;
	        }

	        return false;
	    }

	    // Checks if board is full (tie condition)
	    public static boolean isBoardFull() {
	        for (int i = 0; i < 3; i++) {
	            for (int j = 0; j < 3; j++) {
	                if (board[i][j] == ' ') {
	                    return false;
	                }
	            }
	        }
	        return true;
	    }

	    // Switches between X and O
	    public static void switchPlayer() {
	        if (currentPlayer == 'X') {
	            currentPlayer = 'O';
	        } else {
	            currentPlayer = 'X';
	        }
	    }
	
}
