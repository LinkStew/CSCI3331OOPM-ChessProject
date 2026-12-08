import java.util.ArrayList;

public class Queen extends ChessPiece {
    private Color color;

    // Image includes part of file name based off the piece
    // The rest of the file name is based off the tile
    private String ImageB = "Queen_Black";
    private String ImageW = "Queen_White";

    public Queen(Color c) {
        super(c);
        this.color = c;
    }

    @Override
    public ArrayList<Position<Integer, Integer>> getPossibleMoves(
            int x, int y) {
        ArrayList<Position<Integer, Integer>> moves =
                new ArrayList<Position<Integer, Integer>>();

        for (int step = 1; step < 8; step++) {
            if (withinBoard(x + step, y)) {
                moves.add(new Position<Integer, Integer>(
                        x + step, y));
            }

            if (withinBoard(x - step, y)) {
                moves.add(new Position<Integer, Integer>(
                        x - step, y));
            }

            if (withinBoard(x, y + step)) {
                moves.add(new Position<Integer, Integer>(
                        x, y + step));
            }

            if (withinBoard(x, y - step)) {
                moves.add(new Position<Integer, Integer>( 
                        x, y - step));
            }

            if (withinBoard(x + step, y + step)) {
                moves.add(new Position<Integer, Integer>(
                        x + step, y + step));
            }

            if (withinBoard(x - step, y + step)) {
                moves.add(new Position<Integer, Integer>(
                        x - step, y + step));
            }

            if (withinBoard(x + step, y - step)) {
                moves.add(new Position<Integer, Integer>(
                        x + step, y - step));
            }

            if (withinBoard(x - step, y - step)) {
                moves.add(new Position<Integer, Integer>(
                        x - step, y - step));
            }
        }

        return moves;
    }
}