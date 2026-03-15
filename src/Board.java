public class Board {

    private char[][] grid = {
            { ' ', ' ', ' ' },
            { ' ', ' ', ' ' },
            { ' ', ' ', ' ' }
    };

    public char[][] getGrid() {
        return grid;
    }

    public void setPoint(int row, int col, char symbol) throws InvalidPointException {

        int finalRow = row - 1;
        int finalCol = col - 1;

        if (grid[finalRow][finalCol] != ' ')
            throw new InvalidPointException("La case est déjà prise");

        grid[finalRow][finalCol] = symbol;
    }

    public String getBoard(Board board) {

        String s = "";
        char[][] grid = board.getGrid();

        for (int i = 0; i < 3; i++) {

            s += "|";

            for (int j = 0; j < 3; j++) {
                s += grid[i][j];
                s += "|";
            }

            s += "\n";

        }

        return s;
    }

}
