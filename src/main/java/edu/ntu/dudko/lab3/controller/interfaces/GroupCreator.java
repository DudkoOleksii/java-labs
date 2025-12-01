package edu.ntu.dudko.lab3.controller.interfaces;

import edu.ntu.dudko.lab3.model.Group;
import edu.ntu.dudko.lab3.model.Human;

public interface GroupCreator {
    Group createGroup(String name, Human head);
}
