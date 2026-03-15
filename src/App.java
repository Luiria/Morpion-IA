
public class App {
    public static void main(String[] args) throws Exception {

        try {

            GameEngine game = new GameEngine(true);
            game.askPseudo();

            Board board = new Board();

            game.play(board);

        } catch (InvalidInputException e) {
            System.out.println(e.getMessage());
        } catch (InvalidPointException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }
}