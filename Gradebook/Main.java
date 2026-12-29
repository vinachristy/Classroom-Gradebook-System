package Gradebook;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Student anika = new Student("Anika");
        anika.addGrade(93);
        anika.addGrade(90);
        anika.addGrade(88);
        anika.markAttendance(true);

        Student caleb = new Student("Caleb");
        caleb.addGrade(80);
        caleb.addGrade(83);
        caleb.markAttendance(false);

        List<Person> roster = new ArrayList<>();
        roster.add(anika);
        roster.add(caleb);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE | MMMM | dd");
        String today = LocalDate.now().format(formatter);

        System.out.println("Report Date: " + today);
        System.out.println("----------------------");

        for (Person person : roster) {
            String status = "N/A";
            if (person instanceof Attendable attendable){
                status = attendable.isPresent() ? "Present" : "Absent";
            }

            if (person instanceof Student student) {
                System.out.printf("%s (%s) - Attendance: %s - Avg: %.1f%n",
                        student.getName(), student.showRole(), status, student.getAverage());
            } else {
                System.out.printf("%s (%s) - Attendance: %s%n",
                        person.getName(), person.showRole(), status);
            }
        }
    }
}