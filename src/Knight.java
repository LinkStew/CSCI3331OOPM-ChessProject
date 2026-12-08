import java.util.ArrayList;

public class Knight extends ChessPiece {
    private Color color;

    // Image includes part of file name based off the piece
    // The rest of the file name is based off the tile
    private String ImageB = "Knight_Black";
    private String ImageW = "Knight_White";

    public Knight(Color c) {
        super(c);
        this.color = c;
    }

    @Override
    public ArrayList<Position<Integer, Integer>> getPossibleMoves(
            int x, int y) {
        ArrayList<Position<Integer, Integer>> moves =
                new ArrayList<Position<Integer, Integer>>();

        int[] xMoves = {1, 1, -1, -1, 2, 2, -2, -2};
        int[] yMoves = {2, -2, 2, -2, 1, -1, 1, -1};

        for (int index = 0; index < xMoves.length; index++) {
            if (withinBoard(
                    x + xMoves[index],
                    y + yMoves[index])) {
                moves.add(new Position<Integer, Integer>( 
                        x + xMoves[index],
                        y + yMoves[index])); 
            }
        }

        return moves;
    }
}