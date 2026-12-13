import java.util.ArrayList;
import java.util.Stack;

public class ChessController {
    private ArrayList<ChessPiece> wPieces;
    private ArrayList<ChessPiece> bPieces;
    private Tiles[] tiles;
    private boolean turn;

    public record Move(ChessPiece movedPiece, ChessPiece capturedPiece, int startX, int startY, int endX, int endY, boolean wasPromoted) {}
    Stack<Move> moveStack = new Stack<>();

    private ChessPiece selectedPiece;
    private int selectedX;
    private int selectedY;
    private int targetX;
    private int targetY;
    private boolean gameOver;
    private String statusMessage;

    public ChessController() {
        this.wPieces = new ArrayList<ChessPiece>();
        this.bPieces = new ArrayList<ChessPiece>();
        this.tiles = new Tiles[64];
        this.turn = true;
        this.selectedPiece = null;
        this.selectedX = -1;
        this.selectedY = -1;
        this.targetX = -1;
        this.targetY = -1;
        this.gameOver = false;
        this.statusMessage = "White's turn";
        setupBoard();
    }

    public void setupBoard() {
        this.wPieces.clear();
        this.bPieces.clear();
        this.turn = true;
        this.selectedPiece = null;
        this.selectedX = -1;
        this.selectedY = -1;
        this.gameOver = false;
        this.statusMessage = "White's turn";

        for (int y = 0; y < 8; y++) {
            for (int x = 0; x < 8; x++) {
                Color tileColor = Color.White;
                if ((x + y) % 2 == 0) {
                    tileColor = Color.Black;
                }
                this.tiles[y * 8 + x] = new Tiles(x, y, tileColor);
            }
        }

        // White pieces
        addPiece(new Rook(Color.White), 0, 0);
        addPiece(new Knight(Color.White), 1, 0);
        addPiece(new Bishop(Color.White), 2, 0);
        addPiece(new Queen(Color.White), 3, 0);
        addPiece(new King(Color.White), 4, 0);
        addPiece(new Bishop(Color.White), 5, 0);
        addPiece(new Knight(Color.White), 6, 0);
        addPiece(new Rook(Color.White), 7, 0);

        for (int x = 0; x < 8; x++) {
            addPiece(new Pawn(Color.White), x, 1);
        }

        // Black pieces
        for (int x = 0; x < 8; x++) {
            addPiece(new Pawn(Color.Black), x, 6);
        }

        addPiece(new Rook(Color.Black), 0, 7);
        addPiece(new Knight(Color.Black), 1, 7);
        addPiece(new Bishop(Color.Black), 2, 7);
        addPiece(new Queen(Color.Black), 3, 7);
        addPiece(new King(Color.Black), 4, 7);
        addPiece(new Bishop(Color.Black), 5, 7);
        addPiece(new Knight(Color.Black), 6, 7);
        addPiece(new Rook(Color.Black), 7, 7);

        moveStack.clear();
    }

    public void undoMove() {
        if (moveStack.isEmpty()) {
            return;
        }

        Move previousMove = moveStack.pop();
        ChessPiece captured = previousMove.capturedPiece();
        selectPiece(null);


        if (previousMove.wasPromoted()) {// if wasPromoted was true
            ChessPiece promotedPiece = getTile(previousMove.endX(), previousMove.endY()).getPiece();
            removePiece(promotedPiece);
            addPiece(previousMove.movedPiece(), previousMove.startX(), previousMove.startY());
        }

        getTile(previousMove.startX(), previousMove.startY()).setPiece(previousMove.movedPiece());

        if (captured != null) {
            addPiece(captured, previousMove.endX(), previousMove.endY());
        }

        else {
            getTile(previousMove.endX(), previousMove.endY()).removePiece();
        }

        this.turn = !this.turn;
        this.gameOver = false;
        updateGameStatus();
    }

    private void addPiece(ChessPiece piece, int x, int y) {
        getTile(x, y).setPiece(piece);

        if (piece.getColor() == Color.White) {
            this.wPieces.add(piece);
        } else {
            this.bPieces.add(piece);
        }
    }

    public void handleTileClick(int x, int y) {
        if (this.gameOver || x < 0 || x > 7 || y < 0 || y > 7) {
            return;
        }

        Tiles clickedTile = getTile(x, y);
        ChessPiece clickedPiece = clickedTile.getPiece();
        Color turnColor;
        if (this.turn) {
            turnColor = Color.White;
        } else {
            turnColor = Color.Black;
        }

        if (this.selectedPiece == null) {
            if (clickedPiece != null && clickedPiece.getColor() == turnColor) {
                this.selectedX = x;
                this.selectedY = y;
                selectPiece(clickedPiece);
            }
            return;
        }

        if (x == this.selectedX && y == this.selectedY) {
            selectPiece(null);
            return;
        }

        if (clickedPiece != null && clickedPiece.getColor() == turnColor) {
            this.selectedX = x;
            this.selectedY = y;
            selectPiece(clickedPiece);
            return;
        }

        this.targetX = x;
        this.targetY = y;

        if (isValidMove(this.selectedPiece, this.selectedX, this.selectedY, x, y)) {
            movePiece(this.selectedPiece);
            selectPiece(null);
        } else {
            this.statusMessage = "You can't move there!";
        }
    }

    public void selectPiece(ChessPiece piece) {
        if (this.selectedPiece != null) {
            this.selectedPiece.setUnselect();
        }
        this.selectedPiece = piece;
        if (this.selectedPiece != null) {
            this.selectedPiece.setSelect();
        }

        if (piece == null) {
            this.selectedX = -1;
            this.selectedY = -1;
        }
    }

    public void movePiece(ChessPiece piece) {
        Tiles startTile = getTile(this.selectedX, this.selectedY);
        Tiles endTile = getTile(this.targetX, this.targetY);
        boolean wasPromoted = false;
        ChessPiece endPiece = endTile.getPiece();
        

        if (piece instanceof Pawn) {
            if ((piece.getColor() == Color.White && this.targetY == 7)
                    || (piece.getColor() == Color.Black && this.targetY == 0)) {
                wasPromoted = true;
            }
        }

        Move move = new Move(piece, endPiece, selectedX, selectedY, targetX, targetY, wasPromoted);
        moveStack.push(move);

        if (endTile.containsPiece()) {
            removePiece(endPiece);
        }

        startTile.removePiece();
        endTile.setPiece(piece);

        if (piece instanceof Pawn) {
            if ((piece.getColor() == Color.White && this.targetY == 7)
                    || (piece.getColor() == Color.Black && this.targetY == 0)) {
                upgradePawn((Pawn) piece);
            }
        }

        this.turn = !this.turn;
        updateGameStatus();
    }

    public void removePiece(ChessPiece piece) {
        if (piece.getColor() == Color.White) {
            this.wPieces.remove(piece);
        } else {
            this.bPieces.remove(piece);
        }
    }

    public void upgradePawn(Pawn piece) {
        ChessPiece promoted = piece.promote("queen");
        removePiece(piece);
        getTile(this.targetX, this.targetY).setPiece(promoted);

        if (promoted.getColor() == Color.White) {
            this.wPieces.add(promoted);
        } else {
            this.bPieces.add(promoted);
        }
    }

    private void updateGameStatus() {
        Color nextColor;
        String nextPlayer;
        String winner;

        if (this.turn) {
            nextColor = Color.White;
            nextPlayer = "White";
            winner = "Black";
        } else {
            nextColor = Color.Black;
            nextPlayer = "Black";
            winner = "White";
        }

        boolean inCheck = isKingInCheck(nextColor);
        int validMoveCount = 0;

        for (int startRow = 0; startRow < 8; startRow++) {
            for (int startCol = 0; startCol < 8; startCol++) {
                ChessPiece p = getTile(startRow, startCol).getPiece();

                if (p != null && p.getColor() == nextColor) {
                    for (int endRow = 0; endRow < 8; endRow++) {
                        for (int endCol = 0; endCol < 8; endCol++) {
                            if (isValidMove(p, startRow, startCol, endRow, endCol)) {
                                validMoveCount++;
                            }
                        }
                    }
                }
            }
        }

        if (validMoveCount == 0) {
            this.gameOver = true;
            if (inCheck) {
                this.statusMessage = "Checkmate! " + winner + " wins.  Click anywhere to play again.";
            } else {
                this.statusMessage = "Stalemate! Draw.  Click anywhere to play again.";
            }
        } else if (inCheck) {
            this.statusMessage = nextPlayer + " is in check!";
        } else {
            this.statusMessage = nextPlayer + "'s turn";
        }
    }

    public boolean isValidMove(ChessPiece piece, int startX, int startY, int endX, int endY) {
        if (piece == null || endX < 0 || endX > 7 || endY < 0 || endY > 7) {
            return false;
        }
        if (startX == endX && startY == endY) {
            return false;
        }

        ChessPiece target = getTile(endX, endY).getPiece();
        if (target != null && target.getColor() == piece.getColor()) {
            return false;
        }

        if (!checkPieceMove(piece, startX, startY, endX, endY)) {
            return false;
        }

        ChessPiece[][] boardCopy = new ChessPiece[8][8];
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                boardCopy[row][col] = getTile(row, col).getPiece();
            }
        }

        getTile(startX, startY).setPiece(null);
        getTile(endX, endY).setPiece(piece);

        boolean kingInDanger = isKingInCheck(piece.getColor());

        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                getTile(row, col).setPiece(boardCopy[row][col]);
            }
        }

        return !kingInDanger;
    }

    private boolean checkPieceMove(ChessPiece piece, int startX, int startY, int endX, int endY) {
        ArrayList<Position<Integer, Integer>> moves = piece.getPossibleMoves(startX, startY);
        boolean found = false;

        int i = 0;
        while (i < moves.size()) {
            Position<Integer, Integer> pos = moves.get(i);
            if (pos.getX() == endX && pos.getY() == endY) {
                found = true;
                break;
            }
            i++;
        }

        if (!found) {
            return false;
        }

        ChessPiece target = getTile(endX, endY).getPiece();

        if (piece instanceof Pawn) {
            if (startX == endX) {
                if (target != null) {
                    return false;
                }
                int diffY = endY - startY;
                if (diffY == 2 || diffY == -2) {
                    int middleY = (startY + endY) / 2;
                    if (getTile(startX, middleY).containsPiece()) {
                        return false;
                    }
                }
                return true;
            } else {
                return target != null && target.getColor() != piece.getColor();
            }
        }

        if (piece instanceof Rook || piece instanceof Bishop || piece instanceof Queen) {
            return pathIsClear(startX, startY, endX, endY);
        }

        return true;
    }

    private boolean pathIsClear(int startX, int startY, int endX, int endY) {
        int stepX = 0;
        if (endX > startX) {
            stepX = 1;
        } else if (endX < startX) {
            stepX = -1;
        }

        int stepY = 0;
        if (endY > startY) {
            stepY = 1;
        } else if (endY < startY) {
            stepY = -1;
        }

        int x = startX + stepX;
        int y = startY + stepY;

        while (x != endX || y != endY) {
            if (getTile(x, y).containsPiece()) {
                return false;
            }
            x = x + stepX;
            y = y + stepY;
        }

        return true;
    }

    public boolean isKingInCheck(Color kingColor) {
        int kingX = -1;
        int kingY = -1;

        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                ChessPiece piece = getTile(x, y).getPiece();
                if (piece instanceof King && piece.getColor() == kingColor) {
                    kingX = x;
                    kingY = y;
                }
            }
        }

        if (kingX == -1) {
            return false;
        }

        Color enemyColor;
        if (kingColor == Color.White) {
            enemyColor = Color.Black;
        } else {
            enemyColor = Color.White;
        }

        for (int x = 0; x < 8; x++) {

            for (int y = 0; y < 8; y++) {
                ChessPiece piece = getTile(x, y).getPiece();
                if (piece != null && piece.getColor() == enemyColor) {
                    if (checkPieceMove(piece, x, y, kingX, kingY)) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    public Tiles getTile(int x, int y) {
        return this.tiles[y * 8 + x];
    }

    public boolean isWhiteTurn() {
        return this.turn;
    }

    public boolean isGameOver() {
        return this.gameOver;
    }

    public String getStatusMessage() {
        return this.statusMessage;
    }
}