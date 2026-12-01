//Keira Lee and Deegan Sivley

import java.util.HashSet;

public class Sudoku extends SudokuP{

    //check row
    public static boolean rowValid(char[][] puzzle){
        char[] checker = new char[10];
		int index = 0;
		//check for any repeat in each rows
		for (int i = 0; i < puzzle.length; i++){
			for (int  j = 0; j < puzzle[i].length; j++){
				//if the value is in my checker array it's false
				if(String.valueOf(checker).contains(puzzle[i][j]+"")){
					if(puzzle[i][j] != '.'){
						return false;
					}	
				} else {
					// or it isn't in the checker, should be added, then continue with check
					checker[index++] = puzzle[i][j];
				}
			}
			//System.out.println(checker);		//works: adds . to checker but won't exit because of it
												//haven't tested with invalid
			//clear checker at end of row and set index to 0
			for (int k = 0; k < checker.length; k++){
				checker[k] = ' ';
			} 
			index = 0;
		} 
		return true;
    }
    //check column
		// if it makes it through the rows, check columns next
		public static boolean colValid(char[][] puzzle){
		char[] checker = new char[10];
		int index = 0;
		
		for (int i = 0; i < puzzle[0].length; i++){
			for (int j = 0; j < puzzle.length; j++){
				if(String.valueOf(checker).contains(puzzle[j][i]+"")){
					if (puzzle[j][i] != '.') {
						return false;
					}
				} else {
					checker[index++] = puzzle[j][i];
				}
			}
			//System.out.println(checker);		//similar to row check (because it was based on it)
			//clear checker
			for (int k = 0; k < checker.length; k++){
				checker[k] = ' ';
			}
			index = 0;
		}
		return true;
    }
	// returns True if this is a valid sudoku, no repeats in the current
	// puzzle, returns False otherwise
	public static boolean check(char[][] puzzle){
		//check rows and columns, if either are false it'll return false
		if (!rowValid(puzzle) || !colValid(puzzle)) {
			return false;
		}
		//create sub-arrays for each of the nine boxes
		char[][] sub1 = new char[3][3];
		for (int i = 0; i < 9; i += 3 ) {
			for (int j = 0; j < 9; j += 3){
				// char[][] sub1 = {{puzzle[i][j], puzzle[i][j+1], puzzle[i][j+2]},
				// 			 {puzzle[i+1][j], puzzle[i+1][j+1], puzzle[i+1][j+2]},
				// 			 {puzzle[i+2][j], puzzle[i+2][j+1], puzzle[i+2][j+2]}};
				sub1[0][0] = puzzle[i][j];
				sub1[0][1] = puzzle[i][j+1];
				sub1[0][2] = puzzle[i][j+2];

				sub1[1][0] = puzzle[i+1][j];
				sub1[1][1] = puzzle[i+1][j+1];
				sub1[1][2] = puzzle[i+1][j+2];

				sub1[2][0] = puzzle[i+2][j];
				sub1[2][1] = puzzle[i+2][j+1];
				sub1[2][2] = puzzle[i+2][j+2];
				//System.out.println(toString(sub1));
				//run the row and column validations on the sub-array
				//if any of them are false then return false
// 
//             	if (!rowValid(sub1) || !colValid(sub1)) {
//             		return false;
//             	}
				HashSet<Character> sub2 = new HashSet<>();
				for (int k = 0; k < sub1.length; k++) {
					for (int l = 0; l < sub1[k].length; l++) {
						//System.out.println("before check: " + sub2);
						if (sub2.contains(sub1[k][l]) && sub1[k][l] != '.') {
							return false;
						}
						if (sub1[k][l] != '.'){
							sub2.add(sub1[k][l]);
							//System.out.println("after adding: " + sub2);
							
						}
						
					}
				}
			}
		}
		
		return true;
	}
	// attempts to solve a given sudoku
	// if invalid print "The given sudoku puzzle is invalid"
	// else if unsolvable print "This puzzle is unsolvable"
	// else print solved puzzle and return true
    public static boolean solve (char[][] puzzle) {
    	if(!check(puzzle)){
    		System.out.println("The given sudoku puzzle is invalid");
    		return false;
    	} else if(!solveRecurse(puzzle)) {
    		System.out.println("This puzzle is unsolvable");
    		return false;
    	} else {
    		System.out.println(toString(puzzle));
    		return true;
    	}
    	
    }
	//actually attempting to solve
	// checks each square for a blank
	// recursively checks each valid number for each blank
	public static boolean solveRecurse (char[][] puzzle){
		//iterate through the puzzle
		for (int i = 0; i < puzzle[0].length; i++) {
			for (int j = 0; j < puzzle.length; j++) {
				//check if blank
				if(puzzle[i][j] == '.') {
					for(int digit = 1; digit <= 9; digit++){
						//insert digit 1-9
						puzzle[i][j] = Character.forDigit(digit, 10);
						//check if still valid and if so, it'll try to solve the rest
						if(check(puzzle) && solveRecurse(puzzle)){
							//if so, try to solve the rest
							return true;
						}
						//if invalid or not able to solve, continue later digits
						//also clear the space so it still catches it
						puzzle[i][j] = '.';
					}
					//if it made it through, return false
					return false;
				}
			}
		}
		//default true
		return true;
	}

	public static String toString(char[][] puzzle) {
		// tostring function for each puzzle
		String output = "";
		//for each row
		for (int i = 0; i < puzzle.length; i++){
			//for each column
			for (int j = 0; j < puzzle[i].length; j++){
					// put [ ] arround each digit
					output += "[" + puzzle[i][j] + "] ";
			}
			//newline at end of row
			output += "\n";
		}
		return output;
	}
	public static void main(String[] args){
		char[][] invalid = {{'1', '.', '2', '3', '.', '.', '4', '.', '.'}, 
							{'.', '.', '.', '.', '.', '.', '.', '.', '.'},
							{'.', '2', '.', '.', '.', '.', '.', '.', '.'},
							{'.', '.', '.', '.', '.', '.', '.', '.', '.'},
							{'.', '.', '.', '.', '.', '.', '.', '.', '.'},
							{'.', '.', '.', '.', '.', '.', '.', '.', '.'},
							{'.', '.', '.', '.', '.', '.', '.', '.', '.'},
							{'.', '.', '.', '.', '.', '.', '.', '.', '.'},
							{'.', '.', '.', '.', '.', '.', '.', '.', '.'}};
		//System.out.println(toString(invalid));
		System.out.println("invalid: " + check(invalid));		//should print false
		System.out.println("unsolvable: " + solve(invalid));
		//the solvable one is from the easy nyt puzzle for 11/20/26 (these are always solvable)
		//I will solve this today to prove it
		char[][] solvable = {{'1', '7', '.', '.', '.', '2', '.', '5', '.'}, 
							{'.', '.', '2', '.', '4', '9', '.', '.', '6'},
							{'4', '.', '.', '.', '5', '.', '3', '8', '2'},
							{'5', '.', '9', '.', '2', '.', '.', '4', '1'},
							{'2', '.', '8', '4', '3', '1', '.', '.', '.'},
							{'.', '.', '1', '8', '.', '.', '.', '6', '3'},
							{'6', '2', '.', '.', '.', '8', '7', '.', '.'},
							{'.', '8', '5', '2', '.', '.', '.', '.', '4'},
							{'.', '.', '.', '5', '.', '4', '9', '.', '.'}};
		System.out.println(toString(solvable));
		System.out.println("valid: " + check(solvable));		//should print true
		System.out.println("solvable: " + solve(solvable));

		char[][] unsolvable = {{'1', '7', '6', '.', '.', '2', '.', '5', '.'}, 
							{'.', '.', '2', '.', '4', '9', '.', '.', '6'},
							{'4', '.', '.', '.', '5', '.', '3', '8', '2'},
							{'5', '.', '9', '.', '2', '.', '.', '4', '1'},
							{'2', '.', '8', '4', '3', '1', '.', '.', '.'},
							{'.', '.', '1', '8', '.', '.', '.', '6', '3'},
							{'6', '2', '.', '.', '.', '8', '7', '.', '.'},
							{'.', '8', '5', '2', '.', '.', '.', '.', '4'},
							{'.', '.', '.', '5', '.', '4', '9', '.', '.'}};
		System.out.println("valid: " + check(unsolvable));
		System.out.println("unsolvable: " + solve(unsolvable));

		char[][] hard = {{'8', '.', '.', '.', '.', '3', '.', '.', '4'}, 
						{'.', '.', '.', '.', '.', '.', '.', '7', '.'},
						{'.', '4', '.', '8', '6', '.', '.', '9', '.'},
						{'.', '.', '5', '1', '9', '.', '.', '8', '.'},
						{'.', '.', '.', '3', '.', '.', '6', '.', '.'},
						{'.', '.', '.', '.', '.', '.', '.', '.', '7'},
						{'.', '5', '7', '.', '.', '.', '.', '1', '.'},
						{'.', '6', '.', '.', '.', '5', '.', '.', '2'},
						{'.', '.', '.', '.', '.', '.', '8', '.', '.'}};	
		System.out.println("valid: " + check(hard));
		System.out.println("hard but solvable: " + solve(hard));
	}	
						
}
