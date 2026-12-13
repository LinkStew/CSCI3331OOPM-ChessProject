import java.util.ArrayList;

public class Rook extends ChessPiece {

    // Image includes part of file name based off the piece
    // The rest of the file name is based off the tile

    public Rook(Color c) {
        super(c, "Black Rook", "White Rook", "HL Black Rook", "HL White Rook");
    }

    @Override
    public ArrayList<Position<Integer, Integer>> getPossibleMoves(int x, int y) {
        ArrayList<Position<Integer, Integer>> moves = new ArrayList<Position<Integer, Integer>>();

        int step = 1;
        while (step < 8) {
            int rightX = x + step;
            int leftX = x - step;
            int upY = y + step;
            int downY = y - step;

            // directly forward
            if (withinBoard(x, upY)) {
                moves.add(new Position<Integer, Integer>(x, upY));
            }

            // directly backwards
            if (withinBoard(x, downY)) {
                moves.add(new Position<Integer, Integer>(x, downY));
            }

            if (withinBoard(rightX, y)) {
                moves.add(new Position<Integer, Integer>(rightX, y));
            }

            if (withinBoard(leftX, y)) {
                moves.add(new Position<Integer, Integer>(leftX, y));
            }

            step++;
        }

        return moves;
    }
}
