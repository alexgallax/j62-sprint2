package edu.praktikum.sprint2.ships;

import static edu.praktikum.sprint2.consts.Consts.*;

public class DragonCrew extends SpaceShip {

    private final int crewSize;
    private final String generation;
    private final double shipWeight = 6.4;

    public DragonCrew(int crewSize, String generation) {
        super("Dragon Crew");
        this.crewSize = crewSize;
        this.generation = generation;
    }

    @Override
    public boolean systemCheck() {
        return crewSize > 0;
    }

    @Override
    public int additionalCrew() {
        return GENERATION_2.equals(generation)
                ? NEWER_GENERATION_2_ADDITIONAL_CREW
                : NO_ADDITIONAL_CREW;

        //  Другой вариант кода:
        //
        //  if (GENERATION_2.equals(generation)) {
        //      return NEWER_GENERATION_2_ADDITIONAL_CREW;
        //  } else {
        //      return NO_ADDITIONAL_CREW;
        //  }
    }
}
