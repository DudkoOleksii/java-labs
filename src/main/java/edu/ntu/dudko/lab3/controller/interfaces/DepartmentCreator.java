package edu.ntu.dudko.lab3.controller.interfaces;

import edu.ntu.dudko.lab3.model.Department;
import edu.ntu.dudko.lab3.model.Human;


public interface DepartmentCreator {
    Department createDepartment(String name, Human head);
}
