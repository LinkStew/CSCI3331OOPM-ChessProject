import java.util.ArrayList;

public class King extends ChessPiece {
    // used by super class getImage
    private Color color;

    // Image includes part of file name based off the piece
    // The rest of the file name is based off the tile
    private String ImageB = "King_Black";
    private String ImageW = "King_White";

    public King(Color c) {
        super(c);
        this.color = c;
    }

    @Override
    public ArrayList<Position<Integer, Integer>> getPossibleMoves(
            int x, int y) {
        ArrayList<Position<Integer, Integer>> moves =
                new ArrayList<Position<Integer, Integer>>();

        for (int xChange = -1; xChange <= 1; xChange++) { 
            for (int yChange = -1; yChange <= 1; yChange++) {
                if (xChange != 0 || yChange != 0) {
                    if (withinBoard(
                            x + xChange,
                            y + yChange)) {
                        moves.add(new Position<Integer, Integer>(
                                x + xChange,
                                y + yChange));
                    }
                }
            }
        }

        return moves;
    }
}