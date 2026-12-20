package edu.shapes;

import java.awt.*;

public abstract class AbstractPoly extends AbstractShape {

    protected int [] px;
    protected int [] py;
    private final int pointCount;

    /** Wielokąty: wymagane jest umieszczenie współrzędnych x kolejnych punktów
     *  w tablicy px, natomiast współrzędnych y w tablicy py
     *  Punkty są definiowane względem punktu bazowego: X0, Y0
     */
    protected abstract void updateCoordinates();

    public AbstractPoly(int x0, int y0, Color f, Color b, int points) {
        super(x0, y0, f, b);
        pointCount = points;
        px = new int[pointCount];
        py = new int[pointCount];
    }

    @Override
    protected boolean isPointInside(int xk, int yk) {
        updateCoordinates();
        Polygon p = new Polygon(px, py, pointCount);
        return p.contains(xk, yk);
    }

    @Override
    protected void drawShape(Graphics2D g2d) {
        updateCoordinates();
        g2d.setColor(fillColor);
        g2d.fillPolygon(px, py, pointCount);
        g2d.setColor(borderColor);
        g2d.drawPolygon(px, py, pointCount);
    }

    @Override
    public void moveTo(int x, int y) {
        super.moveTo(x, y);
        updateCoordinates();
    }

}
