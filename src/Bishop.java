import java.util.ArrayList;

public class Bishop extends ChessPiece {
    // used by super class getImage
    private Color color;
    // Image includes part of file name based off the piece
    // The rest of the file name is based off the tile
    private String ImageB = "Rook_Black"; // placeholder
    private String ImageW = "Rook_White"; // placeholder

    public Bishop(Color c) {
        super(c);

    }

    @Override
    public ArrayList<Position<Integer, Integer>> getPossibleMoves(int x, int y) {
        //[index][0] is x coorordinate, [index][1] = y coorordinate
        ArrayList<Position<Integer, Integer>> moves = new ArrayList<Position<Integer, Integer>>();
        
        int step = 1;
        
        // moves forward
        while (x+step < 8) {
            if (withinBoard(x + step, y + step)) {
                moves.add(new Position<Integer,Integer>(x+step, y+step));
            }
            
            if (withinBoard(x - step, y + step)) {
                moves.add(new Position<Integer,Integer>(x-step, y+step));
            }
            step++;
        }

        step = 1;

        // moves back

        while (y-step >= 0) {
            if (withinBoard(x + step, y - step)) {
                moves.add(new Position<Integer,Integer>(x+step, y-step));
            }
            
            if (withinBoard(x - step, y - step)) {
                moves.add(new Position<Integer,Integer>(x-step, y-step));
            }
            step++;
        }


        return moves;

    }

   

}
