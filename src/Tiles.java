public class Tiles {
    private Color color;
    private String image;
    private ChessPiece piece;
    private int x;
    private int y;

    public Tiles(int x, int y, Color color) {
        this.x = x;
        this.y = y;
        this.color = color;
        this.piece = null;
        this.image = "";
    }

    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    public Color getColor() {
        return this.color;
    }

    public void setImage() {
        if (this.piece != null) {
            this.image = this.piece.getImage();
        } else {
            this.image = "";
        }
    }

    public String getImage() {
        return this.image;
    }

    public boolean containsPiece() {
        return this.piece != null;
    }

    public ChessPiece getPiece() {
        return this.piece;
    }

    public void setPiece(ChessPiece p) {
        this.piece = p;
        setImage();
    }

    public void removePiece() {
        this.piece = null;
        setImage();
    }
}