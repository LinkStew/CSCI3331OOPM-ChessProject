import java.util.ArrayList;

public class Bishop extends ChessPiece {

    // used by super class getImage
    // Image includes part of file name based off the piece
    // The rest of the file name is based off the tile

    public Bishop(Color c) {
        super(c, "Black Bishop", "White Bishop", "HL Black Bishop", "HL White Bishop");
    }

    @Override
    public ArrayList<Position<Integer, Integer>> getPossibleMoves(int x, int y) {
        // [index][0] is x coorordinate, [index][1] = y coorordinate
        ArrayList<Position<Integer, Integer>> moves = new ArrayList<Position<Integer, Integer>>();

        int step = 1;

        // moves forward
        while (step < 8) {
            int nextX1 = x + step;
            int nextY1 = y + step;
            int nextX2 = x - step;
            int nextY2 = y - step;

            if (withinBoard(nextX1, nextY1)) {
                moves.add(new Position<Integer, Integer>(nextX1, nextY1));
            }

            if (withinBoard(nextX2, nextY1)) {
                moves.add(new Position<Integer, Integer>(nextX2, nextY1));
            }

            // moves back
            if (withinBoard(nextX1, nextY2)) {
                moves.add(new Position<Integer, Integer>(nextX1, nextY2));
            }

            if (withinBoard(nextX2, nextY2)) {
                moves.add(new Position<Integer, Integer>(nextX2, nextY2));
            }

            step++;
        }

        return moves;
    }
}
