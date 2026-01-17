package com.kodilla.tictactoe;

import com.kodilla.tictactoe.board.Board;
import com.kodilla.tictactoe.game.Game;
import com.kodilla.tictactoe.ranking.RankingManager;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.geometry.Pos;

public class TicTacToe extends Application {

    private final Game game = new Game();
    private final RankingManager rankingManager = new RankingManager();

    private final ImageView[][] cells = new ImageView[3][3];
    private final StackPane[][] panes = new StackPane[3][3];

    private BorderPane root;
    private VBox rankingBox;
    private Label resultLabel;

    private GameMode gameMode;
    private Difficulty difficulty;
    private boolean gameActive;

    private Image xImg;
    private Image oImg;

    @Override
    public void start(Stage stage) {

        xImg = new Image(getClass().getResource("/x.png").toExternalForm());
        oImg = new Image(getClass().getResource("/o.jpg").toExternalForm());

        root = new BorderPane();
        root.setCenter(createMenu());

        Scene scene = new Scene(root, 900, 700);

        stage.setScene(scene);
        stage.setTitle("Tic Tac Toe");
        stage.show();
    }

    // ================= MENU =================
    private VBox createMenu() {

        Label title = new Label("Tic Tac Toe");
        title.setStyle("-fx-font-size: 32px;");

        Button pvp = btn("Player vs Player", () -> startGame(GameMode.PVP, null));
        Button pvb = btn("Player vs Bot", () -> root.setCenter(createDifficultyMenu()));
        Button rank = btn("Ranking", () -> root.setCenter(createRankingScreen()));

        VBox box = new VBox(20, title, pvp, pvb, rank);
        box.setAlignment(Pos.CENTER);
        return box;
    }

    private VBox createDifficultyMenu() {

        Label label = new Label("Difficulty");
        label.setStyle("-fx-font-size: 24px;");

        VBox box = new VBox(15,
                label,
                btn("Easy", () -> startGame(GameMode.PVB, Difficulty.EASY)),
                btn("Medium", () -> startGame(GameMode.PVB, Difficulty.MEDIUM)),
                btn("Hard", () -> startGame(GameMode.PVB, Difficulty.HARD))
        );
        box.setAlignment(Pos.CENTER);
        return box;
    }

    // ================= GAME =================
    private void startGame(GameMode mode, Difficulty diff) {

        game.resetGame();
        gameMode = mode;
        difficulty = diff;
        gameActive = true;

        BorderPane view = new BorderPane();
        view.setTop(createTopPanel());
        view.setCenter(createBoard());
        rankingBox = createRankingBox();
        view.setRight(rankingBox);

        root.setCenter(view);
    }

    private VBox createTopPanel() {

        resultLabel = new Label();
        resultLabel.setStyle("-fx-font-size: 18px;");

        HBox buttons = new HBox(10,
                btn("RESET", this::resetGame),
                btn("MENU", () -> root.setCenter(createMenu()))
        );
        buttons.setAlignment(Pos.CENTER);

        VBox box = new VBox(10, resultLabel, buttons);
        box.setAlignment(Pos.CENTER);
        return box;
    }

    private GridPane createBoard() {

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {

                ImageView iv = new ImageView();
                iv.setFitWidth(120);
                iv.setFitHeight(120);

                StackPane pane = new StackPane(iv);
                pane.setPrefSize(150, 150);
                pane.setStyle("-fx-border-color:black; -fx-border-width:2;");

                int rr = r, cc = c;
                pane.setOnMouseClicked(e -> handleMove(rr, cc));

                cells[r][c] = iv;
                panes[r][c] = pane;

                grid.add(pane, c, r);
            }
        }

        return grid;
    }

    private void handleMove(int r, int c) {

        if (!gameActive) return;

        Board board = game.getBoard();
        if (!board.isEmpty(r, c)) return;

        placeMove(r, c);

        if (checkEnd()) return;

        game.switchPlayer();

        if (gameMode == GameMode.PVB) {
            int[] bot = game.getBotMove(difficulty);
            if (bot != null) {
                placeMove(bot[0], bot[1]);
                checkEnd();
                game.switchPlayer();
            }
        }
    }

    private void placeMove(int r, int c) {

        char p = game.getCurrentPlayerChar();
        cells[r][c].setImage(p == 'X' ? xImg : oImg);
        game.getBoard().makeMove(r, c, p);
    }

    private boolean checkEnd() {

        char p = game.getCurrentPlayerChar();
        Board board = game.getBoard();

        if (board.checkWin(p)) {
            highlightWin(board.getWinningLine(p));
            resultLabel.setText("WYGRYWA: " + p);
            rankingManager.addWin(p == 'X' ? "PLAYER X" :
                    gameMode == GameMode.PVB ? "BOT" : "PLAYER O");
            refreshRanking();
            gameActive = false;
            return true;
        }

        if (board.isDraw()) {
            resultLabel.setText("REMIS");
            gameActive = false;
            return true;
        }

        return false;
    }

    private void highlightWin(int[][] line) {
        for (int[] p : line)
            panes[p[0]][p[1]].setStyle("-fx-background-color: lightgreen; -fx-border-color:black;");
    }

    private void refreshRanking() {
        rankingBox.getChildren().setAll(createRankingBox().getChildren());
    }

    private void resetGame() {
        game.resetGame();
        gameActive = true;
        resultLabel.setText("");
        refreshRanking();
        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 3; c++) {
                cells[r][c].setImage(null);
                panes[r][c].setStyle("-fx-border-color:black;");
            }
    }

    // ================= RANKING =================
    private VBox createRankingBox() {

        VBox box = new VBox(8);
        box.setPrefWidth(180);
        box.setStyle("-fx-border-color:black; -fx-padding:10;");

        box.getChildren().add(new Label("RANKING"));

        rankingManager.getRanking().forEach(
                (k, v) -> box.getChildren().add(new Label(k + ": " + v))
        );
        return box;
    }

    private VBox createRankingScreen() {

        VBox box = new VBox(15);
        box.setAlignment(Pos.CENTER);

        Label title = new Label("RANKING");
        title.setStyle("-fx-font-size: 26px; -fx-font-weight: bold;");
        box.getChildren().add(title);

        if (rankingManager.getRanking().isEmpty()) {
            box.getChildren().add(new Label("Brak danych"));
        } else {
            rankingManager.getRanking().forEach(
                    (k, v) -> box.getChildren().add(new Label(k + ": " + v))
            );
        }

        Button resetRanking = new Button("RESET RANKINGU");
        resetRanking.setFocusTraversable(false);
        resetRanking.setOnAction(e -> {
            rankingManager.resetRanking();
            root.setCenter(createRankingScreen());
        });

        Button back = new Button("POWRÓT");
        back.setFocusTraversable(false);
        back.setOnAction(e -> root.setCenter(createMenu()));

        VBox buttons = new VBox(10, resetRanking, back);
        buttons.setAlignment(Pos.CENTER);

        box.getChildren().add(buttons);

        return box;
    }

    // ================= BUTTON =================
    private Button btn(String text, Runnable action) {
        Button b = new Button(text);
        b.setFocusTraversable(false);
        b.setOnAction(e -> action.run());
        return b;
    }

    public static void main(String[] args) {
        launch(args);
    }
}