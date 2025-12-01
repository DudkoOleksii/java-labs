package edu.ntu.dudko.lab3.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class University extends StructuralUnit {

    private final List<Faculty> faculties;

    public University(String name, Human head) {
        super(validateName(name), Objects.requireNonNull(head, "Head cannot be null"));
        this.faculties = new ArrayList<>();
    }

    public void addFaculty(Faculty faculty) {
        Objects.requireNonNull(faculty, "Faculty cannot be null");
        faculties.add(faculty);
    }

    public List<Faculty> getFaculties() {
        return Collections.unmodifiableList(faculties);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        University that = (University) o;
        return faculties.equals(that.faculties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), faculties);
    }

    private static String validateName(String name) {
        Objects.requireNonNull(name, "Name cannot be null");
        if (name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank");
        }
        return name;
    }
}
