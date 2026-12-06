import java.util.ArrayList;

public class Knight extends ChessPiece {
   private Color color;
   // Image includes part of file name based off the piece
   // The rest of the file name is based off the tile
   private String ImageB = "Rook_Black"; // placeholder
   private String ImageW = "Rook_White"; // placeholder

   public Knight(Color c) {
      super(c);

   }

   @Override
   public ArrayList<Position<Integer, Integer>> getPossibleMoves(int x, int y) {

      ArrayList<Position<Integer, Integer>> moves = new ArrayList<Position<Integer, Integer>>();

      if (withinBoard(x + 1 , y + 2)) {
         moves.add(new Position<Integer, Integer>(x + 1, y + 2));
      }
      if (withinBoard(x - 1, y + 2)) {
         moves.add(new Position<Integer, Integer>(x - 1, y + 2));
      }
      if (withinBoard(x + 1, y - 2)) {
         moves.add(new Position<Integer, Integer>(x + 1, y - 2));
      }
      if (withinBoard(x - 1, y - 2)) {
         moves.add(new Position<Integer, Integer>(x - 1, y - 2));
      }

      return moves;

   }

}
