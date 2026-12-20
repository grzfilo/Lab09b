package edu.shapes;

import java.awt.*;
import java.awt.geom.Area;

public class PolyRectPipe extends AbstractPoly {

    int AA, BB, G;

    public PolyRectPipe(int x0, int y0, Color f, Color b, int AA, int BB, int g) {
        super(x0, y0, f, b, 10);
        this.AA = AA;
        this.BB = BB;
        this.G = g;
    }

    @Override
    protected void updateCoordinates() {
        px[0] = X0;     py[0] = Y0;
        px[1] = X0+AA;  py[1] = Y0;
        px[2] = X0+AA;  py[2] = Y0-BB;
        px[3] = X0;     py[3] = Y0-BB;
        px[4] = X0;     py[4] = Y0;
        px[5] = X0+G;   py[5] = Y0-G;
        px[6] = X0+AA-G;py[6] = Y0-G;
        px[7] = X0+AA-G;py[7] = Y0-BB+G;
        px[8] = X0+G;   py[8] = Y0-BB+G;
        px[9] = X0+G;   py[9] = Y0-G;
    }

    @Override
    protected void drawShape(Graphics2D g2d) {
        int [] ax = new int[4];
        int [] ay = new int[4];
        ax[0] = X0;     ay[0] = Y0;
        ax[1] = X0+AA;  ay[1] = Y0;
        ax[2] = X0+AA;  ay[2] = Y0-BB;
        ax[3] = X0;     ay[3] = Y0-BB;
        Polygon poly = new Polygon(ax, ay, 4);
        int [] bx = new int[4];
        int [] by = new int[4];
        bx[0] = X0+G;   by[0] = Y0-G;
        bx[1] = X0+AA-G;by[1] = Y0-G;
        bx[2] = X0+AA-G;by[2] = Y0-BB+G;
        bx[3] = X0+G;   by[3] = Y0-BB+G;
        Polygon poly2 = new Polygon(bx, by, 4);
        Area area = new Area(poly);
        area.subtract(new Area(poly2));
        g2d.setColor(fillColor);
        g2d.fill(area);
        g2d.setColor(borderColor);
        g2d.draw(area);
    }
}
