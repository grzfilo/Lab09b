package edu.shapes;

/**
 * Interfejs pozwalający na przesunięcie obiektu
 * @author Grzegorz
 */
public interface IMovable {
    /**
     * Przesuwa obiekt o wektor [dx, dy].
     * @param dx przesunięcie w poziomie.
     * @param dy przesunięcie w pionie.
     */
    void moveBy(int dx, int dy);
    /**
     * Przenosi obiekt do współrzędnych x, y.
     * @param x - nowa współrzędna x
     * @param y - nowa współrzędna y
     */
    void moveTo(int x, int y);
}
