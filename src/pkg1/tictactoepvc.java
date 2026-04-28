package pkg1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.Random;

public class tictactoepvc {
	
	static ArrayList<Integer> HumanPlacement = new ArrayList<Integer>(); /*List of Arrays containing
	the spots that have already been used, in this case by the human*/
	static ArrayList<Integer> MachinePlacement = new ArrayList<Integer>(); /*List of Arrays containing
	the spots that have already been used, in this case by the machine*/
	
	private static boolean isGameFinished(char[][] board) {
		String result = checkWinner();
		if (result.length() > 0) {
			print(board);
			System.out.println(result);
			return true;
		}
		return false;
	}
	
	private static String checkWinner() {
		//Each list represents a winning combination
		List topRow = Arrays.asList(1, 2, 3);
		List midRow = Arrays.asList(4, 5, 6);
		List bottomRow = Arrays.asList(7, 8, 9);
		List leftColumn = Arrays.asList(1, 4,7);
		List midColumn = Arrays.asList(2, 5, 8);
		List rightColumn = Arrays.asList(3, 6, 9);
		List cross1 = Arrays.asList(1, 5, 9);
		List cross2 = Arrays.asList(3, 5, 7);
		
		List<List> victory = new ArrayList<List>(); /*a List of the previously mentioned lists, thus
		representing a full list of all winning combinations*/
		victory.add(topRow);
		victory.add(midRow);
		victory.add(bottomRow);
		victory.add(leftColumn);
		victory.add(midColumn);
		victory.add(rightColumn);
		victory.add(cross1);
		victory.add(cross2);
		

		for(List L1 : victory) { //iterates through the Lists in the ArrayList, that represent victory combinations
			if(HumanPlacement.containsAll(L1)) { /*If a victory combination is found in the array of ints
				representing the positions taken by the human, the human wins*/
				return "You won!";
			}
			else if(MachinePlacement.containsAll(L1)) { /*If a victory combination is found in the array of ints
				representing the positions taken by the machine, the machine wins*/
				return "The machine won.";
			}
		}
			
			 if(HumanPlacement.size() + MachinePlacement.size() == 9) { /*if the number of elements in the
			 array of integers that represent the spots taken by the human and machine are equal to 9,
			 the total possible number of spots to take, and no winning combination was found in the
			 previous for loop, then nobody won and its a draw*/
				return "It's a draw!";
			}
		
		return ""; //return nothing if none of the conditions in the for and if loop are met, basically keep playing
	}
	
	private static void playerTurn (char[][] board, Scanner scan) {
		System.out.println("Which position would you like to take (1-9)?");
		int move = scan.nextInt();
	
		while (HumanPlacement.contains(move) || MachinePlacement.contains(move) || move < 1 || move > 9) {
			System.out.println("Position taken! Enter a different number:");
			move = scan.nextInt();
		}
		HumanPlacement.add(move);
		placeMove(board, move, 'X');
	}
	
	private static void computerTurn(char[][] board) {
        Random rand = new Random();
        int computerMove = rand.nextInt(9) + 1;
        
        while (HumanPlacement.contains(computerMove) || MachinePlacement.contains(computerMove)) {
            computerMove = rand.nextInt(9) + 1;
        }
        
        System.out.println("Computer chose " + computerMove);
        MachinePlacement.add(computerMove);
        placeMove(board, computerMove, 'O');
    }
	
	private static void placeMove(char[][] board, int position, char symbol) {
        // Mapping 1-9 to the 5x5 board coordinates
        switch (position) {
            case 1: board[0][0] = symbol; break;
            case 2: board[0][2] = symbol; break;
            case 3: board[0][4] = symbol; break;
            case 4: board[2][0] = symbol; break;
            case 5: board[2][2] = symbol; break;
            case 6: board[2][4] = symbol; break;
            case 7: board[4][0] = symbol; break;
            case 8: board[4][2] = symbol; break;
            case 9: board[4][4] = symbol; break;
        }
    }	

	public static void print(char[][] board) {
		for(int row = 0; row < 5; row++) { //iterating through rows
			for(int col = 0; col < 5; col++) { //iterating through columns
				System.out.print(board[row][col]); //printing out the columns
			}
			System.out.println(); //printing out a new row
		}
		
	}
	
	
		
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		char[][] board = { {' ', '|', ' ', '|', ' '}, //The array of chars that construct the board
				   {'-', '+', '-', '+', '-'},
				   {' ', '|', ' ', '|', ' '},
				   {'-', '+', '-', '+', '-'},
				   {' ', '|', ' ', '|', ' '} };
	
		print(board); //method that prints the board out
		
		while(true) {
		System.out.println("Would you like to play against the machine (1) or multiplayer (2): ");
		int choice = scan.nextInt();
		
		if(choice == 1) {
			
			break; //exit loop if valid
		}else if (choice == 2) {
			
			
			break; //exit loop if valid
		}else {
			System.out.println("Invalid, please try again.");
			//invalid, loop runs again
		}
	}
		
		System.out.println("Reading right to left, each position on the board");
		System.out.println("corresponds to the numbers 1 - 9");
		
		while (true) {
			playerTurn(board, scan);
			if (isGameFinished(board)) {
				break;
			}
			print(board);

			computerTurn(board);
			if (isGameFinished(board)) {
				break;
			}
			print(board);
		}
		scan.close();
	}

}
