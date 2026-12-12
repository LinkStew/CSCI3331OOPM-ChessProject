public class Position<T extends Number, R extends Number> {
    T x;
    R y;

    public Position(T X, R Y) {
        this.x = X;
        this.y = Y;
    }

    public T getX() {
        return x;
    }

    public R getY() {
        return y;
    }

    public void setX(T X) {
        this.x = X;
    }

    public void setY(R Y) {
        this.y = Y;
    }

    public void set(T X, R Y) {
        this.x = X;
        this.y = Y;
    }
}
