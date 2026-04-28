package pkg1;

import java.util.Random;
import java.util.Scanner;

public class main {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
			char[][] board = {{' ', ' ', ' '},
							  {' ', ' ', ' '},
							  {' ', ' ', ' '}};
			printboard(board); 
			
			while (true) {
				playerPlacement(board, scan);
				if (isGameFinished(board)) {
					break;
				}
				printboard(board);
				computerturn(board);
				if (isGameFinished(board)) {
					break;
				} printboard(board);
			}
			scan.close();
	}			
	private static boolean isGameFinished(char[][] board) {
				
			if (hasContestantWon(board, 'X')) {	
			printboard(board);
			System.out.println("Player wins!");
				return true;
		}
				
		if (hasContestantWon(board, 'O')) {	
			printboard(board);
			System.out.println("Computer wins!");
			return true;
		}
		
		for (int i = 0; i < board.length; i++) {
			for (int j = 0; j < board[i].length; j++) {
				if (board[i][j] == ' ') {
					return false;
				}
			}
		}
		printboard(board);
		System.out.println("The game ended in a tie!");
		return true;
	}		
			
	private static boolean hasContestantWon(char[][] board, char symbol) {
		if ((board[0][0] == symbol && board [0][1] == symbol && board [0][2] == symbol) ||
			(board[1][0] == symbol && board [1][1] == symbol && board [1][2] == symbol) ||
			(board[2][0] == symbol && board [2][1] == symbol && board [2][2] == symbol) ||
				
			(board[0][0] == symbol && board [1][0] == symbol && board [2][0] == symbol) ||
			(board[0][1] == symbol && board [1][1] == symbol && board [2][1] == symbol) ||
			(board[0][2] == symbol && board [1][2] == symbol && board [2][2] == symbol) ||
				
			(board[0][0] == symbol && board [1][1] == symbol && board [2][2] == symbol) ||
			(board[0][2] == symbol && board [1][1] == symbol && board [2][0] == symbol) ) {
			return true;
			}
			return false;
		}		
			
	public static void computerturn(char[][] board) {
		Random rand = new Random();
		int computerMove;
		while (true) {
			computerMove = rand.nextInt(9) + 1;
			if (
					isValid(board, Integer.toString(computerMove))) {
				break;
			}
		}
		System.out.println("Computer chose " + computerMove);
		placement1(board, userInput, 'X');
			
	}
	//This is to validate moves
	private static boolean isValid (char[][] board, String string) {
		switch(string) {
		case "1":
			if (board[0][0] == ' ') {
				return true;
			} else {
				return false;
			}
		case "2":
			if (board[0][1] == ' ') {
				return true;
			} else {
				return false;
			}
		case "3":
			if (board[0][2] == ' ') {
				return true;
			} else {
				return false;
			}
		case "4":
			if (board[1][0] == ' ') {
					return true;
			} else {
				return false;
			}
		case "5":
			if (board[1][1] == ' ') {
				return true;
			} else {
				return false;
			}
		case "6":
			if (board[1][2]  == ' ') {
				return true;
			} else {
				return false;
			}
		case "7":
			if (board[2][0]  == ' ') {
				return true;
			} else {
				return false;
			}
		case "8":
			if (board[2][1] == ' ') {
				return true;
			} else {
				return false;
			}
		case "9":
			if (board[2][2] == ' ') {
				return true;
			} else {
				return false;
			}
		default:
				return false;	
		}	
	}
	
	public static void playerPlacement(char[][] board, Scanner scan) {
		String userInput;
		while (true) {
			System.out.println("Where would you like to place? (1-9)");
			userInput = scan.toString();
			if (isValid(board, userInput)) {
				break;
			} else {
				System.out.println(userInput + " Is not valid");
			}
		}
		placement(board, userInput, 'X');
	}
	
	
	
	private static void placement(char[][] board, String userInput, char s) {
		// TODO Auto-generated method stub
		
	}
	//Place position on the board
	public static void placement (char[][] board, String position, char s) {

		switch(position) {
		case "1":
			board[0][0] = s;
			break;
		case "2":
			board[0][1] = s;
			break;
		case "3":
			board[0][2] = s;
			break;
		case "4":
			board[1][0] = s;
			break;
		case "5":
			board[1][1] = s;
			break;
		case "6":
			board[1][2] = s;
			break;
		case "7":
			board[2][0] = s;
			break;
		case "8":
			board[2][1] = s;
			break;
		case "9":
			board[2][2] = s;
			break;
		default:
			System.out.println("Choose a different number");
		}
	}
	//To print out the board
	public static void printboard(char[][] board) {
			System.out.println(board[0][0] + "|" + board[0][1] + "|" + board[0][2]);
			System.out.println("-+-+-");
			System.out.println(board[1][0] + "|" + board[1][1] + "|" + board[1][2]);
			System.out.println("-+-+-");
			System.out.println(board[2][0] + "|" + board[2][1] + "|" + board[2][2]);
		}

	}