package edu.ntu.dudko.lab3.controller.Impl;

import edu.ntu.dudko.lab3.controller.interfaces.FacultyCreator;
import edu.ntu.dudko.lab3.controller.interfaces.UniversityCreator;
import edu.ntu.dudko.lab3.model.Human;
import edu.ntu.dudko.lab3.model.University;

public class UniversityCreatorImpl implements UniversityCreator {
    private final FacultyCreator facultyCreator;

    public UniversityCreatorImpl(FacultyCreator facultyCreator) {
        this.facultyCreator = facultyCreator;
    }

    @Override
    public University createUniversity(String name, Human head) {
        return new University(name, head);
    }

    public FacultyCreator getFacultyCreator() {
        return facultyCreator;
    }
}
