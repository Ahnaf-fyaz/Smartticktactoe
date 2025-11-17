public class Board extends GameBase {
    public Board() {
        super();
    }

    public void print() {
    char[][] grid = getBoard(); // assuming you already have getBoard() method
    System.out.println("---------");
    for (int i = 0; i < 3; i++) {
        System.out.print("| ");
        for (int j = 0; j < 3; j++) {
            System.out.print(grid[i][j] + " | ");
        }
        System.out.println();
        System.out.println("---------");
    }
}    

    public boolean isEmpty(int row, int col) {
        return board[row][col] == ' ';
    }

    public void place(int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    public char[][] getBoard() {
        return board;
    }

    public boolean isMovesLeft() {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                if (this.board[i][j] == ' ')
                    return true;
        return false;
    }

    public int evaluate(char player, char ai) {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == board[i][1] && board[i][1] == board[i][2]) {
                if (board[i][0] == ai) return +10;
                else if (board[i][0] == player) return -10;
            }
            if (board[0][i] == board[1][i] && board[1][i] == board[2][i]) {
                if (board[0][i] == ai) return +10;
                else if (board[0][i] == player) return -10;
            }
        }
        if (board[0][0] == board[1][1] && board[1][1] == board[2][2]) {
            if (board[0][0] == ai) return +10;
            else if (board[0][0] == player) return -10;
        }
        if (board[0][2] == board[1][1] && board[1][1] == board[2][0]) {
            if (board[0][2] == ai) return +10;
            else if (board[0][2] == player) return -10;
        }
        return 0;
    }

    public char checkWinner(char player, char ai) {
        int score = evaluate(player, ai);
        if (score == 10) return ai;
        else if (score == -10) return player;
        else if (!isMovesLeft()) return 'D';
        return ' ';
    }
}
