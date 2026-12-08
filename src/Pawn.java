import java.util.ArrayList;

public class Pawn extends ChessPiece {
    private Color color;

    // Image includes part of file name based off the piece
    // The rest of the file name is based off the tile
    private String ImageB = "Pawn_Black";
    private String ImageW = "Pawn_White";

    public Pawn(Color c) {
        super(c);
        this.color = c;
    }

    @Override
    public ArrayList<Position<Integer, Integer>> getPossibleMoves(
            int x, int y) {
        ArrayList<Position<Integer, Integer>> moves =
                new ArrayList<Position<Integer, Integer>>();  

        int direction = 1;

        if (this.color == Color.Black) {
            direction = -1;
        }

        if (withinBoard(x, y + direction)) {
            moves.add(new Position<Integer, Integer>(
                    x, y + direction));
        }

        return moves;
    }

    public ChessPiece promote(String pieceName) {
        if (pieceName.equalsIgnoreCase("queen")) {
            return new Queen(this.color); 
        } else if (pieceName.equalsIgnoreCase("rook")) { 
            return new Rook(this.color);
        } else if (pieceName.equalsIgnoreCase("bishop")) {
            return new Bishop(this.color);
        }

        return new Knight(this.color);
    }
}