import java.util.Scanner;

public class Main
{
    public static char[][] newGameBoard() {
        char[][] gameBoard = new char[6][5];
        // Empty in every position
        for (int i = 0; i < 6; i++) {
            for (int j = 0; j < 5; j++) {
                gameBoard[i][j] = ' ';
            }
        }
        // Characters to randomly put and how much can be put
        int sCount = 3;
        int yCount = 2;
        int asterikCount = 1;
        while (sCount > 0 || yCount > 0 || asterikCount > 0) {
            // Random row
            int randomRow = (int)(Math.random() * 6);
            // Random column
            int randomColumn = (int)(Math.random() * 5);
            // If array only has the blank spot
            if (gameBoard[randomRow][randomColumn] == ' ') {
                // place an S until all gone
                if (sCount > 0) {
                    gameBoard[randomRow][randomColumn] = 'S';
                    sCount--;
                    // Place a Y until all gone
                } else if (yCount > 0) {
                    gameBoard[randomRow][randomColumn] = 'Y';
                    yCount--;
                    // Place an * until all gone
                } else {
                    gameBoard[randomRow][randomColumn] = '*';
                    asterikCount--;
                }
            }
        }
        
        return gameBoard;
    }
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char[][] gameBoard = newGameBoard();
        // Description
        System.out.println("It is a 6 x 5 board. There's 3 S's, 2 Y's, and 1 *. Find the one you want!");
        System.out.println("What character? [S | Y | *]:");
        // Input for character
        char character = input.next().charAt(0);
        // Tracks if character has been found
        boolean foundChar = false;
        // While it hasn't been found
        while (!foundChar) {
            // Input for row and column (guess)
            System.out.println("Enter a row [0-5]:");
            int row = input.nextInt();
            System.out.println("Enter a column [0-4]:");
            int column = input.nextInt();
            
            // If they guess correctly
            if (gameBoard[row][column] == character) {
                System.out.println("Correct! Good job!");
                foundChar = true;
            // If they don't (empty space)
            } else if (gameBoard[row][column] == ' ') {
                System.out.println("Hmm.. this is an empty spot. Perhaps try again?");
            // If they don't (different character)
            } else {
                System.out.println("Woah! You found a character, just not the one you were looking for...");
            }
            
            // Quit option
            System.out.println("Want to quit? [yes/no]:");
            String quit = input.next();
            if (quit.equalsIgnoreCase("yes")) {
                System.out.println("GAME OVER!");
                break;
            }
        }
        
    }
}
