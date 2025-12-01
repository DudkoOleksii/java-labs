package edu.ntu.dudko.lab3.view;

import edu.ntu.dudko.lab3.model.*;

public class UniversityDisplayer {

    public void displayUniversityStructure(University university) {
        System.out.println("-------- University Structure --------");
        System.out.printf("University: %s%n", university.getName());
        System.out.printf("Rector: %s%n", university.getHead().getFullName());
        university.getFaculties().forEach(this::displayFacultyDetails);
    }

    private void displayFacultyDetails(Faculty faculty) {
        System.out.printf("%nFaculty: %s%n", faculty.getName());
        System.out.printf("Dean: %s%n", faculty.getHead().getFullName());
        faculty.getDepartments().forEach(this::displayDepartmentDetails);
    }

    private void displayDepartmentDetails(Department department) {
        System.out.printf("%nDepartment: %s%n", department.getName());
        System.out.printf("Head: %s%n", department.getHead().getFullName());
        department.getGroups().forEach(this::displayGroupDetails);
    }

    private void displayGroupDetails(Group group) {
        System.out.printf("%nGroup: %s%n", group.getName());
        System.out.printf("Curator: %s%n", group.getHead().getFullName());
        System.out.println("Students:");
        group.getStudents().forEach(this::displayStudentDetails);
    }

    private void displayStudentDetails(Student student) {
        System.out.printf("  - %s (ID: %s)%n", student.getFullName(), student.getStudentId());
    }
}
