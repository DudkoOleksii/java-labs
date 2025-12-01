package edu.ntu.dudko.lab3.controller.interfaces;

import edu.ntu.dudko.lab3.model.Faculty;
import edu.ntu.dudko.lab3.model.Human;

public interface FacultyCreator {
    Faculty createFaculty(String name, Human head);
}
