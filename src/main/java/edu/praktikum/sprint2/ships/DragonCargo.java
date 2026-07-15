package edu.praktikum.sprint2.ships;

public class DragonCargo extends SpaceShip {

    private final double maxCargo = 6.0;
    private final double cargoWeight;

    public DragonCargo(double cargoWeight) {
        super("Dragon Cargo");
        this.cargoWeight = cargoWeight;
    }

    @Override
    public boolean systemCheck() {
        return cargoWeight <= maxCargo;
    }
}
