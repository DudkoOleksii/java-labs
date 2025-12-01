package edu.ntu.dudko.lab3.controller.Impl;


import edu.ntu.dudko.lab3.controller.interfaces.DepartmentCreator;
import edu.ntu.dudko.lab3.controller.interfaces.GroupCreator;
import edu.ntu.dudko.lab3.model.Department;
import edu.ntu.dudko.lab3.model.Human;

public class DepartmentCreatorImpl implements DepartmentCreator {
    private final GroupCreator groupCreator;

    public DepartmentCreatorImpl(GroupCreator groupCreator) {
        this.groupCreator = groupCreator;
    }

    @Override
    public Department createDepartment(String name, Human head) {
        return new Department(name, head);
    }

    public GroupCreator getGroupCreator() {
        return groupCreator;
    }
}