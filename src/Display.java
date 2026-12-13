import javafx.beans.value.ChangeListener;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;

public class Display {

    private GridPane grid;
    private BorderPane panel;
    private HBox playerTurn;
    private ChessController control;
    private Label turnLabel;
    private StackPane[][] tilePanes;

    private Button reset;
    private Button undo;

    private static final double BOARD_DISPLAY_WIDTH = 672;
    private static final double BOARD_DISPLAY_HEIGHT = 711;
    private static final double TILE_SIZE = 75.68;
    private static final int PIECE_SIZE = 64;

    private static final String IMAGE_PATH = "images/";

    public Display(ChessController control) {
        this.control = control;
        this.panel = new BorderPane();
        this.grid = new GridPane();
        this.tilePanes = new StackPane[8][8];
        this.turnLabel = new Label("It's White's turn!");
        this.reset = new Button("Reset");
        this.undo = new Button("Undo");

        this.turnLabel.setStyle(
                "-fx-text-fill: black; -fx-font-size: 16px; -fx-font-weight: bold;");

        this.playerTurn = new HBox(this.reset, this.turnLabel, this.undo);
        this.playerTurn.setAlignment(Pos.CENTER);
        this.playerTurn.setSpacing(15);

        reset.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent e) {
                control.setupBoard();
                updateBoard();
            }
        });

        undo.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent e) {
                // control.undo or whatever
                updateBoard();
            }
        });

        this.panel.setTop(this.playerTurn);

        this.panel.setOnMouseClicked(
                new EventHandler<MouseEvent>() {
                    @Override
                    public void handle(MouseEvent event) {
                        if (control.isGameOver()) {
                            control.setupBoard();
                            updateBoard();
                        }
                    }
                });

        Image boardImage = new Image(
                "file:" + IMAGE_PATH + "Board.png");

        ImageView board = new ImageView(boardImage);
        board.setFitWidth(BOARD_DISPLAY_WIDTH);
        board.setFitHeight(BOARD_DISPLAY_HEIGHT);

        this.grid.setAlignment(Pos.CENTER);
        this.grid.setHgap(0);
        this.grid.setVgap(0);

        for (int row = 0; row < 8; row++) {
            for (int x = 0; x < 8; x++) {
                StackPane tile = new StackPane();
                tile.setPrefSize(TILE_SIZE, TILE_SIZE);
                this.tilePanes[x][row] = tile;

                int tileX = x;
                int tileY = row;

                tile.setOnMouseClicked(
                        new EventHandler<MouseEvent>() {
                            @Override
                            public void handle(MouseEvent event) {
                                if (!control.isGameOver()) {
                                    control.handleTileClick(tileX, 7 - tileY);
                                    updateBoard();
                                    event.consume();
                                }
                            }
                        });
                
                // we can use a lambda function here to pass in the ChangeListener parameters
                // setStyle based off properties from the JavaFX CSS style guide, in this case the color
                tile.hoverProperty().addListener( (value, hovered, hovering) -> {
                    if (hovering) {
                        tile.setStyle("-fx-background-color: rgba(255, 255, 255, 0.5)");
                    }

                    else { // if "hovered" / not hovering
                        tile.setStyle("");
                    }
                });

                this.grid.add(tile, x, row);
            }
        }

        StackPane centerWrapper = new StackPane();
        centerWrapper.getChildren().addAll(
                board,
                this.grid);

        this.panel.setCenter(centerWrapper);

        updateBoard();
    }

    private void updateBoard() {
        String status = this.control.getStatusMessage();

        if (status != null) {
            if (status.equals("White's turn")) {
                this.turnLabel.setText("It's White's turn!");
            } else if (status.equals("Black's turn")) {
                this.turnLabel.setText("It's Black's turn!");
            } else {
                this.turnLabel.setText(status);
            }
        } else if (this.control.isGameOver()) {
            this.turnLabel.setText("Game over");
        } else if (this.control.isWhiteTurn()) {
            this.turnLabel.setText("It's White's turn!");
        } else {
            this.turnLabel.setText("It's Black's turn!");
        }

        for (int y = 0; y < 8; y++) {
            for (int x = 0; x < 8; x++) {
                StackPane tile = this.tilePanes[x][7 - y];
                tile.getChildren().clear();

                ChessPiece piece = this.control.getTile(x, y).getPiece();

                if (piece != null) {
                    ImageView image = getPieceImage(piece.getImage());
                    tile.getChildren().add(image);
                }
            }
        }
    }

    private ImageView getPieceImage(String imageName) {
        Image image = new Image(
                "file:" + IMAGE_PATH + imageName + ".png");

        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(PIECE_SIZE);
        imageView.setFitHeight(PIECE_SIZE);

        return imageView;
    }

    public BorderPane getBorderPane() {
        return this.panel;
    }
}
