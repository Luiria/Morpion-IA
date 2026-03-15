public class ConsoleDisplay implements IGame {

    @Override
    public void display(Board board) {
        System.out.println(board.getBoard(board));
    }
}