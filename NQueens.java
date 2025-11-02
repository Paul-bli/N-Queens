

public class NQueens {

    static int N = 4;

    // ld is an array where its indices indicate row - col + N - 1
    // (N - 1) is for shifting the difference to store negative indices
    static int[] ld = new int[30];

    // rd is an array where its indices indicate row + col
    // Used to check whether a queen can be placed on right diagonal
    static int[] rd = new int[30];

    // cl is an array where its indices indicate column
    // Used to check whether a queen can be placed in that row or not
    static int[] cl = new int[30];

    // Utility function to print the solution
    static void printSolution(int board[][]) {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Recursive utility function to solve N-Queen problem
    static boolean solveNQUtil(int board[][], int col) {
        // Base case: If all queens are placed, return true
        if (col >= N) {
            return true;
        }

        // Try placing this queen in all rows one by one
        for (int i = 0; i < N; i++) {
            // Check if a queen can be placed
            if ((ld[i - col + N - 1] != 1 && rd[i + col] != 1) && cl[i] != 1) {
                // Place the queen
                board[i][col] = 1;
                ld[i - col + N - 1] = rd[i + col] = cl[i] = 1;

                // Recur to place the rest of the queens
                if (solveNQUtil(board, col + 1)) {
                    return true;
                }

                // If placing queen in board[i][col] doesn't lead to a solution,
                // then remove queen (BACKTRACK)
                board[i][col] = 0;
                ld[i - col + N - 1] = rd[i + col] = cl[i] = 0;
            }
        }

        // If the queen cannot be placed in any row, return false
        return false;
    }

    // Function to solve the N Queen problem using Backtracking
    static boolean solveNQ() {
        int board[][] = {
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0},
            {0, 0, 0, 0}
        };

        if (!solveNQUtil(board, 0)) {
            System.out.println("Solution does not exist");
            return false;
        }

        printSolution(board);
        return true;
    }

    // Driver code
    public static void main(String[] args) {
        solveNQ();
    }
}
