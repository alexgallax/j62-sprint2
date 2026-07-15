package edu.praktikum.sprint2.spaceship;

import edu.praktikum.sprint2.ships.SpaceShip;

public class SpacePort {

    public void launchShip(SpaceShip ship) {
        if (ship.systemCheck()) {
            ship.launch();
        }
    }

    public void launchShips(SpaceShip[] ships) {
        for (SpaceShip ship : ships) {
            if (ship.systemCheck()) {
                ship.launch();
            }
        }

        //  Другой вариант кода:
        //
        //  for (int i = 0; i < ships.length; i++) {
        //      if (ships[i].systemCheck()) {
        //          ships[i].launch();
        //      }
        //  }
    }
}
