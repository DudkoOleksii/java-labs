package edu.ntu.dudko.lab3.controller.Impl;

import edu.ntu.dudko.lab3.controller.interfaces.HumanCreator;
import edu.ntu.dudko.lab3.model.Human;
import edu.ntu.dudko.lab3.model.Sex;

public class HumanCreatorImpl implements HumanCreator {

    @Override
    public Human createHuman(String firstName, String lastName, String patronymic, Sex sex) {
        return new Human(firstName, lastName, patronymic, sex);
    }
}
