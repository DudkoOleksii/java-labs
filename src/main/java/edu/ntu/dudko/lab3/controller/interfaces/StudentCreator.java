package edu.ntu.dudko.lab3.controller.interfaces;

import edu.ntu.dudko.lab3.model.Sex;
import edu.ntu.dudko.lab3.model.Student;

public interface StudentCreator {
    Student createStudent(String firstName, String lastName, String patronymic, Sex sex, String studentId, String birthDate);
}
