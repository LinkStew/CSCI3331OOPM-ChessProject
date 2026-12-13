import java.util.ArrayList;

public class Queen extends ChessPiece {

    // Image includes part of file name based off the piece
    // The rest of the file name is based off the tile

    public Queen(Color c) {
        super(c, "Black Queen", "White Queen", "HL Black Queen", "HL White Queen");
    }

    @Override
    public ArrayList<Position<Integer, Integer>> getPossibleMoves(int x, int y) {
        ArrayList<Position<Integer, Integer>> moves = new ArrayList<Position<Integer, Integer>>();

        int step = 1;
        while (step < 8) {
            int plusX = x + step;
            int minusX = x - step;
            int plusY = y + step;
            int minusY = y - step;

            // directly forward
            if (withinBoard(x, plusY)) {
                moves.add(new Position<Integer, Integer>(x, plusY));
            }

            // directly backwards
            if (withinBoard(x, minusY)) {
                moves.add(new Position<Integer, Integer>(x, minusY));
            }

            if (withinBoard(plusX, y)) {
                moves.add(new Position<Integer, Integer>(plusX, y));
            }

            if (withinBoard(minusX, y)) {
                moves.add(new Position<Integer, Integer>(minusX, y));
            }

            // moves forward diagonal
            if (withinBoard(plusX, plusY)) {
                moves.add(new Position<Integer, Integer>(plusX, plusY));
            }

            if (withinBoard(minusX, plusY)) {
                moves.add(new Position<Integer, Integer>(minusX, plusY));
            }

            // moves back diagonal
            if (withinBoard(plusX, minusY)) {
                moves.add(new Position<Integer, Integer>(plusX, minusY));
            }

            if (withinBoard(minusX, minusY)) {
                moves.add(new Position<Integer, Integer>(minusX, minusY));
            }

            step++;
        }

        return moves;
    }
}
