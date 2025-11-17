public class AI extends GameBase {
    private Board board;

    public AI(Board board) {
        super();
        this.board = board;
    }

    private int minimax(int depth, boolean isMax, char player, char ai) {
        int score = board.evaluate(player, ai);

        if (score == 10 || score == -10) return score;
        if (!board.isMovesLeft()) return 0;

        char[][] grid = board.getBoard();

        if (isMax) {
            int best = -1000;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (grid[i][j] == ' ') {
                        grid[i][j] = ai;
                        best = Math.max(best, minimax(depth + 1, false, player, ai));
                        grid[i][j] = ' ';
                    }
                }
            }
            return best;
        } else {
            int best = 1000;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (grid[i][j] == ' ') {
                        grid[i][j] = player;
                        best = Math.min(best, minimax(depth + 1, true, player, ai));
                        grid[i][j] = ' ';
                    }
                }
            }
            return best;
        }
    }

    public int[] findBestMove(char player, char ai) {
        int bestVal = -1000;
        int[] bestMove = {-1, -1};
        char[][] grid = board.getBoard();

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (grid[i][j] == ' ') {
                    grid[i][j] = ai;
                    int moveVal = minimax(0, false, player, ai);
                    grid[i][j] = ' ';
                    if (moveVal > bestVal) {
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
