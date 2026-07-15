package edu.praktikum.sprint2.ships;

public class Soyuz extends SpaceShip {

    private int crewSize = 3;

    public Soyuz() {
        super("Союз");
    }

    public Soyuz(int crewSize) {
        super("Союз");
        this.crewSize = crewSize;
    }

    @Override
    public boolean systemCheck() {
        return crewSize >= 3;
    }
}
