package edu.ntu.dudko.lab3.controller.Impl;

import edu.ntu.dudko.lab3.controller.interfaces.GroupCreator;
import edu.ntu.dudko.lab3.controller.interfaces.StudentCreator;
import edu.ntu.dudko.lab3.model.Group;
import edu.ntu.dudko.lab3.model.Human;

public class GroupCreatorImpl implements GroupCreator {
    private final StudentCreator studentCreator;

    public GroupCreatorImpl(StudentCreator studentCreator) {
        this.studentCreator = studentCreator;
    }

    @Override
    public Group createGroup(String name, Human head) {
        return new Group(name, head);
    }

    public StudentCreator getStudentCreator() {
        return studentCreator;
    }
}
