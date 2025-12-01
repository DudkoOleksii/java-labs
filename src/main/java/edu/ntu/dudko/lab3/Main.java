package edu.ntu.dudko.lab3;

import edu.ntu.dudko.lab3.controller.builder.UniversityBuilder;
import edu.ntu.dudko.lab3.model.University;
import edu.ntu.dudko.lab3.view.UniversityDisplayer;

public final class Main {

    private Main() {
        throw new UnsupportedOperationException("Main class cannot be instantiated");
    }

    public static void main(String[] args) {
        UniversityBuilder builder = new UniversityBuilder();
        University university = builder.createTypicalUniversity();

        if (university == null) {
            throw new IllegalStateException("UniversityBuilder returned null");
        }

        UniversityDisplayer displayer = new UniversityDisplayer();
        displayer.displayUniversityStructure(university);
    }
}
