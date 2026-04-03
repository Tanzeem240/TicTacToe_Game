// -----------------Main.java--------------
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TicTacToe.initializeBoard();

        System.out.println("Select Mode:");
        System.out.println("1. Human vs AI");
        System.out.println("2. Human vs Human");
        int mode = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Player 1 name: ");
        String p1 = sc.nextLine();

        String p2 = "AI";

        if (mode == 2) {
            System.out.print("Enter Player 2 name: ");
            p2 = sc.nextLine();
        }

        // Symbol selection
        System.out.print(p1 + ", choose your symbol (X or O): ");
        char p1Symbol = sc.next().toUpperCase().charAt(0);

        while (p1Symbol != 'X' && p1Symbol != 'O') {
            System.out.print("Invalid! Choose X or O: ");
            p1Symbol = sc.next().toUpperCase().charAt(0);
        }

        char p2Symbol = (p1Symbol == 'X') ? 'O' : 'X';

        char current = 'X'; // X always starts

        while (true) {

            TicTacToe.displayBoard();

            if (mode == 2 || (mode == 1 && current == p1Symbol)) {

                String player = (current == p1Symbol) ? p1 : p2;

                System.out.println(player + " (" + current + ") turn");

                System.out.print("Enter row (0-2): ");
                int r = sc.nextInt();
                System.out.print("Enter column (0-2): ");
                int c = sc.nextInt();

                if (r < 0 || r > 2 || c < 0 || c > 2 || TicTacToe.board[r][c] != '-') {
                    System.out.println("Invalid move!");
                    continue;
                }

                TicTacToe.board[r][c] = current;

            } else {
                // AI move
                int[] move = TicTacToe.findBestMove(p2Symbol, p1Symbol);
                TicTacToe.board[move[0]][move[1]] = p2Symbol;
                System.out.println("AI played: " + move[0] + " " + move[1]);
            }

            // Check win
            if (TicTacToe.checkWin(current)) {
                TicTacToe.displayBoard();
                String winner = (current == p1Symbol) ? p1 : p2;
                System.out.println(winner + " wins!");
                break;
            }

            // Check draw
            if (!TicTacToe.isMovesLeft()) {
                TicTacToe.displayBoard();
                System.out.println("Draw!");
                break;
            }

            // Switch player
            current = (current == 'X') ? 'O' : 'X';
        }

        sc.close();
    }
}