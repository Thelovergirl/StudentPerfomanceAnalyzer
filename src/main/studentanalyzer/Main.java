package main.studentanalyzer;

import main.studentanalyzer.data.CSVReader;
import main.studentanalyzer.model.Student;
import main.studentanalyzer.services.StatisticalAnalysis;

import java.util.Collections;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        CSVReader reader = new CSVReader();

        List<Student> students = reader.readStudentInfo("dataset/student.csv");
        System.out.println("Total students = "+ students.size());

        //Get each student information
         for (Student s:students) {
             System.out.println(
                     s.getName() + " | " +
                     s.getID() + " | " +
                     s.getMarks() + " | " +
                     s.getStudyhours()
             );
         }
        System.out.println();
        System.out.println();

        StatisticalAnalysis stats = new StatisticalAnalysis();

        stats.displaySummary(students);

    }
}
