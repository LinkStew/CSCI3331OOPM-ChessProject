import java.util.ArrayList;

public class Rook extends ChessPiece {
    private Color color;
    // Image includes part of file name based off the piece
    // The rest of the file name is based off the tile
    private String ImageB = "Rook_Black"; // placeholder
    private String ImageW = "Rook_White"; // placeholder

    public Rook(Color c) {
        super(c);

    }

    @Override
    public ArrayList<Position<Integer, Integer>> getPossibleMoves(int x, int y) {

        ArrayList<Position<Integer, Integer>> moves = new ArrayList<Position<Integer, Integer>>();

        int step = 1;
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
