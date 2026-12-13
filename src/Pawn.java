import java.util.ArrayList;

public class Pawn extends ChessPiece {

    // Image includes part of file name based off the piece
    // The rest of the file name is based off the tile

    public Pawn(Color c) {
        super(c, "Black Pawn", "White Pawn", "HL Black Pawn", "HL White Pawn");
    }

    @Override
    public ArrayList<Position<Integer, Integer>> getPossibleMoves(int x, int y) {
        ArrayList<Position<Integer, Integer>> moves = new ArrayList<Position<Integer, Integer>>();

        int direction = 1;
        int startRow = 1;

        if (getColor() == Color.Black) {
            direction = -1;
            startRow = 6;
        }

        int oneStepY = y + direction;
        if (withinBoard(x, oneStepY)) {
            moves.add(new Position<Integer, Integer>(x, oneStepY));
        }

        int twoStepY = y + (direction * 2);
        if (y == startRow && withinBoard(x, twoStepY)) {
            moves.add(new Position<Integer, Integer>(x, twoStepY));
        }

        if (withinBoard(x + 1, oneStepY)) {
            moves.add(new Position<Integer, Integer>(x + 1, oneStepY));
        }

        if (withinBoard(x - 1, oneStepY)) {
            moves.add(new Position<Integer, Integer>(x - 1, oneStepY));
        }

        return moves;
    }

    public ChessPiece promote(String pieceName) {
        if (pieceName.equalsIgnoreCase("queen")) {
            return new Queen(getColor());
        } else if (pieceName.equalsIgnoreCase("rook")) {
            return new Rook(getColor());
        } else if (pieceName.equalsIgnoreCase("bishop")) {
            return new Bishop(getColor());
        }

        return new Knight(getColor());
    }
}
