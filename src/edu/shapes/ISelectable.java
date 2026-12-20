package edu.shapes;

/**
 * Interfejs dający możliwość sprawdzenia, czy punkt (xk, yk) 
 * leży wewnątrz obszaru ograniczonego konturem danego obiektu.
 * @author Grzegorz
 */
public interface ISelectable {
    /**
     * Sprawdzenie punktu (xk, yk)
     * @param xk współrzędna X sprawdzanego punktu
     * @param yk współrzędna Y sprawdzanego punktu
     * @return odpowiedź, czy punkt leży wewnątrz konturu obiektu
     */
    boolean select(int xk, int yk);
}
