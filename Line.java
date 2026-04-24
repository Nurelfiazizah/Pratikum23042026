/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pratikum23042026;

/**
 *
 * @author HP
 */
    import java.awt.Point;

public class Line {
    private Point begin;
    private Point end;

    // Constructor 1
    public Line(int x1, int y1, int x2, int y2) {
        this.begin = new Point(x1, y1);
        this.end = new Point(x2, y2);
    }

    // Constructor 2
    public Line(Point begin, Point end) {
        this.begin = begin;
        this.end = end;
    }

    // Getter & Setter
    public Point getBegin() {
        return begin;
    }

    public void setBegin(Point begin) {
        this.begin = begin;
    }

    public Point getEnd() {
        return end;
    }

    public void setEnd(Point end) {
        this.end = end;
    }

    // Set koordinat
    public void setBeginXY(int x, int y) {
        begin.x = x;
        begin.y = y;
    }

    public void setEndXY(int x, int y) {
        end.x = x;
        end.y = y;
    }

    // Get koordinat
    public int[] getBeginXY() {
        return new int[]{begin.x, begin.y};
    }

    public int[] getEndXY() {
        return new int[]{end.x, end.y};
    }

    // Hitung panjang garis
    public double getLength() {
        int xDiff = end.x - begin.x;
        int yDiff = end.y - begin.y;
        return Math.sqrt(xDiff * xDiff + yDiff * yDiff);
    }

    // Override toString biar bisa diprint
    @Override
    public String toString() {
        return "Line[(" + begin.x + "," + begin.y + ") -> (" 
                + end.x + "," + end.y + ")]";
    
    }
}


