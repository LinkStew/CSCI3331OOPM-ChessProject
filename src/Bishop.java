package src;

import java.util.ArrayList;

public class Bishop extends ChessPiece {
    // used by super class getImage
    private Color color;

    // Image includes part of file name based off the piece
    // The rest of the file name is based off the tile
    private String ImageB = "Bishop_Black";
    private String ImageW = "Bishop_White";

    public Bishop(Color c) {
        super(c);
        this.color = c;
    }

    @Override
    public ArrayList<Position<Integer, Integer>> getPossibleMoves(
            int x, int y) {
        ArrayList<Position<Integer, Integer>> moves =
                new ArrayList<Position<Integer, Integer>>();

        for (int step = 1; step < 8; step++) {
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