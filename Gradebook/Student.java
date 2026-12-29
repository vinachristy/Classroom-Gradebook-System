package Gradebook;

import java.util.ArrayList;
import java.util.List;

public class Student extends Person implements Attendable {
    private final List<Double> grades = new ArrayList<>();
    private boolean present;

    public Student(String name) {
        super(name);
    }

    @Override
    public String showRole() {
        return "Student";
    }

    public void addGrade(double grade) {
        grades.add(grade);
    }

    public double getAverage() {
        if (grades.isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;;
        for (double grade : grades) {
            sum += grade;
        }
        return sum / grades.size();
    }
    @Override
    public void markAttendance(boolean present){
        this.present = present;
    }

    @Override
    public boolean isPresent() {
        return present;

    }
}
