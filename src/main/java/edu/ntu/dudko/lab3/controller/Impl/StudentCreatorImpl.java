package edu.ntu.dudko.lab3.controller.Impl;

import edu.ntu.dudko.lab3.controller.interfaces.StudentCreator;
import edu.ntu.dudko.lab3.model.Sex;
import edu.ntu.dudko.lab3.model.Student;

public class StudentCreatorImpl implements StudentCreator {
    
    @Override
    public Student createStudent(String firstName, String lastName, String patronymic, Sex sex, String studentId, String birthDate) {
        return new Student(firstName, lastName, patronymic, sex, studentId, birthDate);
    }
}
