package models;

public class Point {
    private double x;
    private double y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double distance(Point dest) {
        double differencex = dest.x - this.x;
        double differencey = dest.y - this.y;
        return Math.sqrt(differencex * differencex + differencey * differencey);
    }

    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}