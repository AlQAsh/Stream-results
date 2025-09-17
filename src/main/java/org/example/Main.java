package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import org.example.Student;
import org.example.StudentInfo;

import java.util.List;
import java.util.Map;


public class Main {
    public static void main(String[] args) {
        List<Student> students = StudentInfo.createStudents();
        Map<String, Double> averageGrades = StudentInfo.calculateAverageGrades(students);
        StudentInfo.printAverageGrades(averageGrades);
    }
}