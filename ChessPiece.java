import java.util.ArrayList;

abstract class ChessPiece {
    private Color color;
    private String ImageB;
    private String ImageW;

    public ChessPiece(Color c) {
        this.color = c;
    }

    abstract ArrayList<Position<Integer, Integer>> getPossibleMoves(int x, int y);

     public String getImage(){
        if(color == Color.Black){
            return ImageB;
        }
        return ImageW;
        
    }

     public boolean withinBoard(int x, int y) {
        if(x > 8 || x < 0 || y > 8 || y < 0 ){
            return false;
        }
        return true;

    }
        
    
}
