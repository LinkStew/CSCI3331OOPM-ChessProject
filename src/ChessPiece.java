import java.util.ArrayList;

abstract class ChessPiece {
    private Color color;
    private String ImageB;
    private String ImageW;
    private String selected_ImageB;
    private String selected_ImageW;
    private boolean isSelected;

    public ChessPiece(Color c) {
        this.color = c;
    }

    public ChessPiece(Color c, String imageB, String imageW, String selected_imageB, String selected_imageW) {
        this.color = c;
        this.ImageB = imageB;
        this.ImageW = imageW;
        this.selected_ImageB = selected_imageB;
        this.selected_ImageW = selected_imageW;
    }

    abstract ArrayList<Position<Integer, Integer>> getPossibleMoves(int x, int y);

    public Color getColor() {
        return this.color;
    }

    public void setSelect() {
        this.isSelected = true;
    }

    public void setUnselect() {
        this.isSelected = false;
    }

    public String getImage() {
        if (isSelected) {
            if (color == Color.Black) {
                return selected_ImageB;
            }
            return selected_ImageW;
        }
        else {
            if (color == Color.Black) {
                return ImageB;
            }
            return ImageW;
        }
    }

    public boolean withinBoard(int x, int y) {
        if (x > 7 || x < 0 || y > 7 || y < 0) {
            return false;
        }
        return true;
    }
}
