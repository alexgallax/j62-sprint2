package edu.praktikum.sprint2.ships;

public interface Expandable {

    default int additionalCrew() {
        return 0;
    }
}
