import java.util.ArrayList;

public class King extends ChessPiece {
   // used by super class getImage
   private Color color;
   // Image includes part of file name based off the piece
   // The rest of the file name is based off the tile
   private String ImageB = "Rook_Black"; // placeholder
   private String ImageW = "Rook_White"; // placeholder

   public King(Color c) {
      super(c);

   }

   @Override
   public ArrayList<Position<Integer, Integer>> getPossibleMoves(int x, int y) {

      ArrayList<Position<Integer, Integer>> moves = new ArrayList<Position<Integer, Integer>>();

      if (withinBoard(x + 1, y)) {
         moves.add(new Position<Integer, Integer>(x + 1, y));
      }
      if (withinBoard(x + 1, y + 1)) {
         moves.add(new Position<Integer, Integer>(x + 1, y + 1));
      }
      if (withinBoard(x, y + 1)) {
         moves.add(new Position<Integer, Integer>(x, y + 1));
      }
      if (withinBoard(x - 1, y + 1)) {
         moves.add(new Position<Integer, Integer>(x - 1, y + 1));

      }
      if (withinBoard(x - 1, y)) {
         moves.add(new Position<Integer, Integer>(x - 1, y));
      }
      if (withinBoard(x - 1, y - 1)) {
         moves.add(new Position<Integer, Integer>(x - 1, y - 1));

      }
      if (withinBoard(x, y - 1)) {
         moves.add(new Position<Integer, Integer>(x, y - 1));
      }
      if (withinBoard(x + 1, y - 1)) {
         moves.add(new Position<Integer, Integer>(x + 1, y));
      }

      return moves;

   }

}
