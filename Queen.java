import java.util.ArrayList;

public class Queen extends ChessPiece {
    private Color color;
    // Image includes part of file name based off the piece
    // The rest of the file name is based off the tile
    private String ImageB = "Rook_Black"; // placeholder
    private String ImageW = "Rook_White"; // placeholder

    public Queen(Color c) {
        super(c);

    }

    @Override
    public ArrayList<Position<Integer, Integer>> getPossibleMoves(int x, int y) {

        ArrayList<Position<Integer, Integer>> moves = new ArrayList<Position<Integer, Integer>>();

        int step = 1;
        // moves forward diagonal
        // moves forward
        while (y + step < 8) {
            if (withinBoard(x + step, y + step)) {
                moves.add(new Position<Integer, Integer>(x + step, y + step));
            }

            if (withinBoard(x - step, y + step)) {
                moves.add(new Position<Integer, Integer>(x - step, y + step));
            }
            step++;

        }

        step = 1;
        // moves back diagonal
        while (x - step < 0) {
            if (withinBoard(x - step, y - step)) {
                moves.add(new Position<Integer, Integer>(x - step, y - step));
            }

            if (withinBoard(x + step, y - step)) {
                moves.add(new Position<Integer, Integer>(x + step, y - step));
            }
            step++;
            if (x - step < 0) {
                break;
            }
        }

        step = 1;
        // directly forward
        while (y + step < 8) {
            if (withinBoard(x, y + step)) {
                moves.add(new Position<Integer, Integer>(x, y + step));
            }
            step++;
        }

        step = 1;
        // directly backwards
        while (y - step >= 0) {
            if (withinBoard(x, y - step)) {
                moves.add(new Position<Integer, Integer>(x, y - step));
            }
            step++;
        }

        return moves;
    }

}
