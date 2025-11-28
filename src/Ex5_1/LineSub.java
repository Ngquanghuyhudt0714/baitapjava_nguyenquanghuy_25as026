package Ex5_1;

public class LineSub extends Point {
    private Point end;

    public LineSub(int beginX, int beginY, int EndX, int EndY) {
        super(beginX, beginY);
        this.end = new Point(EndX, EndY);
    }

    public LineSub(Point begin, Point end) {
        super(begin.getX(), begin.getY());
        this.end = end;
    }

    public Point getbegin() {
        return new Point(getX(), getY());
    }
    public int getBeginX() {
        return getX();
    }
    public int getBeginY() {
        return getY();
    }
    public void setBeginX(int x) {
        setX(x);
    }
    public void setBeginY(int y) {
        setY(y);
    }
    public void setBeginXY(int x,int y) {
        end.setXY(x, y);
    }

}
}
