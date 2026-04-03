//--------TicTacToe.java------------
// Tanzeem Shaikh-101585484
// Daviti Sidana-101540372
// Isha-1010588052
// Bravo Hannah-101127115
public class TicTacToe {

    static char[][] board = new char[3][3];

    // Initialize board
    static void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }
    }

    // Display board (formatted)
    static void displayBoard() {
        System.out.println("\nBoard:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(" " + board[i][j] + " ");
                if (j < 2) System.out.print("|");
            }
            if (i < 2) System.out.println("\n-----------");
        }
        System.out.println();
    }

    // Check if moves left
    static boolean isMovesLeft() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (board[i][j] == '-')
                    return true;
        return false;
    }

    // Check win
    static boolean checkWin(char p) {

        // rows
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == p && board[i][1] == p && board[i][2] == p)
                return true;
        }

        // columns
        for (int j = 0; j < 3; j++) {
            if (board[0][j] == p && board[1][j] == p && board[2][j] == p)
                return true;
        }

        // diagonals
        if (board[0][0] == p && board[1][1] == p && board[2][2] == p)
            return true;

        if (board[0][2] == p && board[1][1] == p && board[2][0] == p)
            return true;

        return false;
    }

    // Evaluate board
    static int evaluate(char ai, char human) {
        if (checkWin(human)) return +10;
        if (checkWin(ai)) return -10;
        return 0;
    }

    // Minimax algorithm
    static int minimax(boolean isMax, char ai, char human) {

        int score = evaluate(ai, human);

        if (score == 10 || score == -10)
            return score;

        if (!isMovesLeft())
            return 0;

        if (isMax) {
            int best = -1000;

            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {

                    if (board[i][j] == '-') {

                        board[i][j] = human;

                        best = Math.max(best, minimax(false, ai, human));

                        board[i][j] = '-';
                    }
                }
            }
            return best;

        } else {
            int best = 1000;

            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {

                    if (board[i][j] == '-') {

                        board[i][j] = ai;

                        best = Math.min(best, minimax(true, ai, human));

                        board[i][j] = '-';
                    }
                }
            }
            return best;
        }
    }

    // Find best move
    static int[] findBestMove(char ai, char human) {

        int bestVal = 1000;
        int[] bestMove = {-1, -1};

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {

                if (board[i][j] == '-') {

                    board[i][j] = ai;

                    int moveVal = minimax(true, ai, human);

                    board[i][j] = '-';

                    if (moveVal < bestVal) {
                        bestMove[0] = i;
                        bestMove[1] = j;
                        bestVal = moveVal;
                    }
                }
            }
        }

        return bestMove;
    }
}