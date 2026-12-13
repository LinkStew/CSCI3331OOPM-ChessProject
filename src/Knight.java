import java.util.ArrayList;

public class Knight extends ChessPiece {

    // Image includes part of file name based off the piece
    // The rest of the file name is based off the tile

    public Knight(Color c) {
        super(c, "Black Knight", "White Knight", "HL Black Knight", "HL White Knight");
    }

    @Override
    public ArrayList<Position<Integer, Integer>> getPossibleMoves(int x, int y) {
        ArrayList<Position<Integer, Integer>> moves = new ArrayList<Position<Integer, Integer>>();

        int[] xMoves = { 1, 1, -1, -1, 2, 2, -2, -2 };
        int[] yMoves = { 2, -2, 2, -2, 1, -1, 1, -1 };

        int index = 0;
        while (index < xMoves.length) {
            int newX = x + xMoves[index];
            int newY = y + yMoves[index];

            if (withinBoard(newX, newY)) {
                moves.add(new Position<Integer, Integer>(newX, newY));
            }
            index++;
        }

        return moves;
    }
}
