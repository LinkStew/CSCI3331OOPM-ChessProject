import java.util.ArrayList;

abstract class ChessPiece {
    private Color color;
    private String ImageB;
    private String ImageW;

    public ChessPiece(Color c) {
        this.color = c;
    }

    public ChessPiece(Color c, String imageB, String imageW) {
        this.color = c;
        this.ImageB = imageB;
        this.ImageW = imageW;
    }

    abstract ArrayList<Position<Integer, Integer>> getPossibleMoves(int x, int y);

    public Color getColor() {
        return this.color;
    }

    public String getImage() {
        if (color == Color.Black) {
            return ImageB;
        }
        return ImageW;
    }

    public boolean withinBoard(int x, int y) {
        if (x > 7 || x < 0 || y > 7 || y < 0) {
            return false;
        }
        return true;
    }
}
