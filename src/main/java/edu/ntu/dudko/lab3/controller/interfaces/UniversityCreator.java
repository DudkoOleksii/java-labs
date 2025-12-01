package edu.ntu.dudko.lab3.controller.interfaces;

import edu.ntu.dudko.lab3.model.Human;
import edu.ntu.dudko.lab3.model.University;

public interface UniversityCreator {
    University createUniversity(String name, Human head);
}
