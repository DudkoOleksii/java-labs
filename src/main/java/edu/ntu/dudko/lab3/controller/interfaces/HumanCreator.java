package edu.ntu.dudko.lab3.controller.interfaces;

import edu.ntu.dudko.lab3.model.Human;
import edu.ntu.dudko.lab3.model.Sex;

public interface HumanCreator {
    Human createHuman(String firstName, String lastName, String patronymic, Sex sex);
}
