package edu.praktikum.sprint2;

import edu.praktikum.sprint2.ships.DragonCargo;
import edu.praktikum.sprint2.ships.DragonCrew;
import edu.praktikum.sprint2.ships.Soyuz;
import edu.praktikum.sprint2.ships.SpaceShip;
import edu.praktikum.sprint2.spaceship.SpacePort;

import static edu.praktikum.sprint2.consts.Consts.GENERATION_2;

public class Main {

    public static void main(String[] args) {
        SpaceShip soyuz1 = new Soyuz();
        SpaceShip soyuz2 = new Soyuz(2);

        SpaceShip dragonCargo = new DragonCargo(2.5);

        SpaceShip dragonCrew = new DragonCrew(2, GENERATION_2);

        SpacePort spacePort = new SpacePort();

        System.out.println(soyuz1.additionalCrew());
        System.out.println(dragonCrew.additionalCrew());

        spacePort.launchShip(soyuz1);
        spacePort.launchShip(soyuz2);
        spacePort.launchShip(dragonCargo);
        spacePort.launchShip(dragonCrew);

        SpaceShip[] ships = {
                soyuz1, soyuz2, dragonCargo, dragonCrew
        };

        spacePort.launchShips(ships);
    }
}
