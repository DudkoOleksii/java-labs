package edu.ntu.dudko.lab5.database;

import edu.ntu.dudko.lab3.model.Sex;
import edu.ntu.dudko.lab3.model.Student;
import edu.ntu.dudko.lab5.service.StudentDAO;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DatabaseInitializer {
    private final StudentDAO studentDAO;

    public DatabaseInitializer() {
        this.studentDAO = new StudentDAO();
    }

    public void initializeDatabase() {
        List<Student> students = createStudentList();
        for (Student student : students) {
            studentDAO.addStudent(student);
        }
    }

    private List<Student> createStudentList() {
        List<Student> students = new ArrayList<>();
        String[] maleFirstNames = {"James", "Daniel", "Matthew", "Andrew", "Joshua",
                "Ethan", "Alexander", "Ryan", "Benjamin", "Jacob"};
        String[] femaleFirstNames = {"Emily", "Olivia", "Sophia", "Isabella", "Mia",
                "Ava", "Charlotte", "Ella", "Lily", "Grace"};
        String[] lastNames = {"Anderson", "Johnson", "Smith", "Williams", "Brown",
                "Jones", "Garcia", "Martinez", "Rodriguez", "Lee"};

        LocalDate startDate = LocalDate.of(2005, 1, 10);

        for (int i = 0; i < 20; i++) {
            String firstName;
            Sex sex;
            if (i % 2 == 0) {
                firstName = maleFirstNames[i / 2];
                sex = Sex.MALE;
            } else {
                firstName = femaleFirstNames[i / 2];
                sex = Sex.FEMALE;
            }

            String lastName = lastNames[i % lastNames.length];
            String middleName = "Middle" + (i + 1);
            String studentId = String.format("ST2025%03d", i + 1);
            LocalDate birthDate = startDate.plusWeeks(i * 4); // кожного студента +4 тижні

            students.add(new Student(firstName, lastName, middleName, sex, studentId, birthDate.toString()));
        }

        return students;
    }
}
