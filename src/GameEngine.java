import java.util.Scanner;

public class GameEngine {

    private String pseudo;
    private int winner = 0; // 0=in progress 1=player 2=IA 3=null
    private boolean playerturn;
    private boolean playerBegin;
    private IGame display = new ConsoleDisplay();

    private static Scanner sc = new Scanner(System.in);

    GameEngine(boolean playerBegin) {
        this.playerBegin = playerBegin;
    }

    public String getPseudo() {
        return pseudo;
    }

    public boolean getPlayerTurn() {
        return this.playerturn;
    }

    public boolean getPlayerBegin() {
        return this.playerBegin;
    }

    public void setPlayerturn(boolean playerturn) {
        this.playerturn = playerturn;
    }

    public void initTurn() {
        if (this.playerBegin)
            this.setPlayerturn(true);
        else
            this.setPlayerturn(false);
    }

    public void askPseudo() {
        System.out.print("Ton nom : ");
        this.pseudo = sc.nextLine();
    }

    public void displayGame(Board board) {
        this.display.display(board);
    }

    public void addPoint(Board board, int row, int col, char symbole) throws InvalidPointException {
        board.setPoint(row, col, symbole);
    }

    public void playerTurn(Board board) throws InvalidInputException, InvalidPointException {

        System.out.print("Ligne (1-3) : ");
        int row = sc.nextInt();
        System.out.print("Colonne (1-3) : ");
        int col = sc.nextInt();

        if (row < 1 || row > 3 || col < 1 || col > 3) {
            throw new InvalidInputException("Entré invalide");
        }

        this.addPoint(board, row, col, 'X');

    }

    public String extractContentJson(String fullJson) {
        int keyPos = fullJson.indexOf("\"content\":\"");
        if (keyPos == -1)
            return "{}";

        int start = keyPos + "\"content\":\"".length();
        int end = start;

        // Trouver le guillemet de fin qui n'est pas échappé
        while (end < fullJson.length()) {
            if (fullJson.charAt(end) == '"' && fullJson.charAt(end - 1) != '\\') {
                break;
            }
            end++;
        }

        String raw = fullJson.substring(start, end);

        // Dé-échappement simple
        return raw.replace("\\\"", "\"");
    }

    public void IATurn(Board board) throws Exception {
        IAService ai = new IAService(); // Implémentation IA

        String fullJson = ai.askAi("""
                Tu es un joueur de morpion. C’est ton tour de jouer.
                Tu dois répondre uniquement avec un JSON contenant la ligne et la colonne où tu veux poser ton pion.
                Le JSON doit avoir exactement cette forme : {\"row\": 1, \"col\": 1}
                Ne mets rien d’autre, pas de texte, pas de commentaires, rien.

                Voici le plateau actuel :
                """ + board.getBoard(board));

        String reponse = this.extractContentJson(fullJson);
        
        int rowIndex = reponse.indexOf("\"row\":");
        int colIndex = reponse.indexOf("\"col\":");

        if (rowIndex == -1 || colIndex == -1) {
            throw new InvalidInputException("Impossible de trouver row: ou col: dans la réponse IA.");
        }

        int row = Integer.parseInt(
                reponse.substring(rowIndex + 6, reponse.indexOf(",", rowIndex)).trim());

        int col = Integer.parseInt(
                reponse.substring(colIndex + 6, reponse.indexOf("}", colIndex)).trim());

        this.addPoint(board, row, col, 'O');
    }

    public void nextTurn(Board board) throws Exception, InvalidInputException, InvalidPointException {

        if (this.playerturn)
            playerTurn(board);
        else
            IATurn(board);

        this.playerturn = !this.playerturn;

    }

    public void checkVictoryConditions(Board board) {

        int isTaken = 0;
        char winnerSymbol = ' ';
        char[][] grid = board.getGrid();

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++)
                if (grid[i][j] != ' ')
                    isTaken++;

        }

        if (isTaken == 9) {
            winner = 3;
            return;
        }

        for (int i = 0; i < 3; i++) {
            if (grid[0][i] != ' ' && grid[0][i] == grid[1][i] && grid[1][i] == grid[2][i])
                winnerSymbol = grid[0][i];
        }

        for (int i = 0; i < 3; i++) {
            if (grid[i][0] != ' ' && grid[i][0] == grid[i][1] && grid[i][1] == grid[i][2])
                winnerSymbol = grid[i][0];
        }

        if (grid[0][0] != ' ' && grid[0][0] == grid[1][1] &
                grid[1][1] == grid[2][2])
            winnerSymbol = grid[0][0];

        if (grid[0][2] != ' ' && grid[0][2] == grid[1][1] &
                grid[1][1] == grid[2][0])
            winnerSymbol = grid[0][2];

        if (winnerSymbol == 'X')
            winner = 1;
        else if (winnerSymbol == 'O')
            winner = 2;

    }

    public void displayVictory() {

        if (winner == 0)
            return;

        if (winner == 1)
            System.out.println("Victoire de " + this.pseudo);
        else if (winner == 2)
            System.out.println("Victoire de l'IA");
        else if (winner == 3)
            System.out.println("Égalité");

    }

    public void play(Board board) throws Exception, InvalidInputException, InvalidPointException {

        this.initTurn();

        while (winner == 0) {
            this.displayGame(board);
            this.nextTurn(board);
            this.checkVictoryConditions(board);

            if (winner != 0) {
                this.displayGame(board);
                this.displayVictory();
            }
        }

    }
}
