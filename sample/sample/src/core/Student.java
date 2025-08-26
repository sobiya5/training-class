package core;

import java.util.List;

public class Student {
    public record student(int regno, String stdname) {}

    public static void main(String[] args) {
        
        List<student> students = List.of(
            new student(101, "sobi"),
            new student(102, "zobi"),
            new student(103, "dolly"),
            new student(104, "imaa")
        );

        
        for (student s : students) {
            System.out.println("Reg No: " + s.regno());
            System.out.println("Name: " + s.stdname());
            System.out.println("James gosling released a white paper saying:/n\"Multiple Inheritance is compeletly removed in java\"");
            System.out.println("--------------------------");
        }
    }
}
