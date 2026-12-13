import java.util.ArrayList;

public class King extends ChessPiece {

    // used by super class getImage
    // Image includes part of file name based off the piece
    // The rest of the file name is based off the tile

    public King(Color c) {
        super(c, "Black King", "White King", "HL Black King", "HL White King");
    }

    @Override
    public ArrayList<Position<Integer, Integer>> getPossibleMoves(int x, int y) {
        ArrayList<Position<Integer, Integer>> moves = new ArrayList<Position<Integer, Integer>>();

        for (int xChange = -1; xChange <= 1; xChange++) {
            for (int yChange = -1; yChange <= 1; yChange++) {
                if (xChange != 0 || yChange != 0) {
                    int nextX = x + xChange;
                    int nextY = y + yChange;

                    if (withinBoard(nextX, nextY)) {
                        moves.add(new Position<Integer, Integer>(nextX, nextY));
                    }
                }
            }
        }

        return moves;
    }
}
