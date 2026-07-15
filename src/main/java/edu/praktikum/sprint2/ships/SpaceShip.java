package edu.praktikum.sprint2.ships;

abstract public class SpaceShip implements Expandable {

    private String name;

    public SpaceShip(String name) {
        this.name = name;
    }

    abstract public boolean systemCheck();

    public void launch() {
        System.out.println(name + " взлетел");
    }
}
