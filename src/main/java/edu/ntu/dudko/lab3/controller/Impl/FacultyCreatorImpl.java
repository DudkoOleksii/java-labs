package edu.ntu.dudko.lab3.controller.Impl;

import edu.ntu.dudko.lab3.controller.interfaces.DepartmentCreator;
import edu.ntu.dudko.lab3.controller.interfaces.FacultyCreator;
import edu.ntu.dudko.lab3.model.Faculty;
import edu.ntu.dudko.lab3.model.Human;

public class FacultyCreatorImpl implements FacultyCreator {
    private final DepartmentCreator departmentCreator;

    public FacultyCreatorImpl(DepartmentCreator departmentCreator) {
        this.departmentCreator = departmentCreator;
    }

    @Override
    public Faculty createFaculty(String name, Human head) {
        return new Faculty(name, head);
    }

    public DepartmentCreator getDepartmentCreator() {
        return departmentCreator;
    }
}
