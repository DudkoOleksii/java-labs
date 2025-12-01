package edu.ntu.dudko.lab3.controller.builder;

import edu.ntu.dudko.lab3.controller.Impl.*;
import edu.ntu.dudko.lab3.controller.interfaces.*;
import edu.ntu.dudko.lab3.model.*;
import java.util.Map;

public class UniversityBuilder {

    private final HumanCreator humanCreator;
    private final StudentCreator studentCreator;
    private final GroupCreator groupCreator;
    private final DepartmentCreator departmentCreator;
    private final FacultyCreator facultyCreator;
    private final UniversityCreator universityCreator;

    // Всі рядкові літерали в Map
    private static final Map<String, String> STRINGS = Map.ofEntries(
            Map.entry("rectorFirstName", "John"),
            Map.entry("rectorLastName", "Peterson"),
            Map.entry("rectorMiddleName", "Michael"),
            Map.entry("universityName", "National Technical University"),

            Map.entry("deanFirstName", "Helen"),
            Map.entry("deanLastName", "Kovalenko"),
            Map.entry("deanMiddleName", "Peter"),
            Map.entry("csFacultyName", "Faculty of Computer Science"),

            Map.entry("headFirstName", "Sergey"),
            Map.entry("headLastName", "Melnyk"),
            Map.entry("headMiddleName", "Alexander"),
            Map.entry("softwareDeptName", "Software Engineering Department"),

            Map.entry("curatorFirstName", "Maria"),
            Map.entry("curatorLastName", "Shevchenko"),
            Map.entry("curatorMiddleName", "Vasyl"),
            Map.entry("firstYearGroupName", "SE-101"),

            Map.entry("student1FirstName", "Oleh"),
            Map.entry("student1LastName", "Melnychenko"),
            Map.entry("student1MiddleName", "Tarasovych"),
            Map.entry("student1Id", "ST2024001"),
            Map.entry("student1Birthday", "22.03.2005"),

            Map.entry("student2FirstName", "Kateryna"),
            Map.entry("student2LastName", "Holub"),
            Map.entry("student2MiddleName", "Mykhailivna"),
            Map.entry("student2Id", "ST2024002"),
            Map.entry("student2Birthday", "29.03.2006"),

            Map.entry("student3FirstName", "Mykola"),
            Map.entry("student3LastName", "Savchuk"),
            Map.entry("student3MiddleName", "Romanovych"),
            Map.entry("student3Id", "ST2024003"),
            Map.entry("student3Birthday", "20.07.2005")
    );

    public UniversityBuilder() {
        this.humanCreator = new HumanCreatorImpl();
        this.studentCreator = new StudentCreatorImpl();
        this.groupCreator = new GroupCreatorImpl(studentCreator);
        this.departmentCreator = new DepartmentCreatorImpl(groupCreator);
        this.facultyCreator = new FacultyCreatorImpl(departmentCreator);
        this.universityCreator = new UniversityCreatorImpl(facultyCreator);
    }

    public University createTypicalUniversity() {
        Human rector = humanCreator.createHuman(
                STRINGS.get("rectorFirstName"),
                STRINGS.get("rectorLastName"),
                STRINGS.get("rectorMiddleName"),
                Sex.MALE
        );
        University university = universityCreator.createUniversity(
                STRINGS.get("universityName"), rector
        );

        Faculty csFaculty = createComputerScienceFaculty();
        university.addFaculty(csFaculty);

        return university;
    }

    private Faculty createComputerScienceFaculty() {
        Human dean = humanCreator.createHuman(
                STRINGS.get("deanFirstName"),
                STRINGS.get("deanLastName"),
                STRINGS.get("deanMiddleName"),
                Sex.FEMALE
        );
        Faculty faculty = facultyCreator.createFaculty(
                STRINGS.get("csFacultyName"), dean
        );

        Department software = createSoftwareDepartment();
        faculty.addDepartment(software);

        return faculty;
    }

    private Department createSoftwareDepartment() {
        Human head = humanCreator.createHuman(
                STRINGS.get("headFirstName"),
                STRINGS.get("headLastName"),
                STRINGS.get("headMiddleName"),
                Sex.MALE
        );
        Department department = departmentCreator.createDepartment(
                STRINGS.get("softwareDeptName"), head
        );

        Group group = createFirstYearGroup();
        department.addGroup(group);

        return department;
    }

    private Group createFirstYearGroup() {
        Human curator = humanCreator.createHuman(
                STRINGS.get("curatorFirstName"),
                STRINGS.get("curatorLastName"),
                STRINGS.get("curatorMiddleName"),
                Sex.FEMALE
        );
        Group group = groupCreator.createGroup(
                STRINGS.get("firstYearGroupName"), curator
        );

        populateGroup(group);

        return group;
    }

    private void populateGroup(Group group) {
        for (int i = 1; i <= 3; i++) {
            String prefix = "student" + i;

            Sex sex = (i == 2) ? Sex.FEMALE : Sex.MALE; // або зберігати у Map для гнучкості

            group.addStudent(studentCreator.createStudent(
                    STRINGS.get(prefix + "FirstName"),
                    STRINGS.get(prefix + "LastName"),
                    STRINGS.get(prefix + "MiddleName"),
                    sex,
                    STRINGS.get(prefix + "Id"),
                    STRINGS.get(prefix + "Birthday")
            ));
        }
    }


}
