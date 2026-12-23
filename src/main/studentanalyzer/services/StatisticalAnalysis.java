package main.studentanalyzer.services;

import main.studentanalyzer.model.Student;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class StatisticalAnalysis {
    // VALIDATE STUDENTS
    public void validateStudents(List<Student> students) {

        if (students == null || students.isEmpty()){
            throw new IllegalArgumentException("The student list can not be null or  empty");
        }

        for(Student s: students) {
            if(s == null) {
                throw new IllegalArgumentException("A student can not have a null record");
            }
            // validate marks
            double marks = s.getMarks();
            if(!Double.isFinite(marks) || marks<0 || marks>100) {
                throw new IllegalArgumentException("Student mark is invalid.");
            }

            // validate student hours
            double studyHours = s.getStudyhours();
            if(!Double.isFinite(studyHours) || studyHours<0) {
                throw new IllegalArgumentException("Invalid study hours ");
            }
        }

    }
    //GETTING SORTED MARKS
    public List<Double> getSortedMarks(List<Student> students){
        validateStudents(students);
        List<Double> marks = new ArrayList<>();

        for(Student s: students) {
            marks.add(s.getMarks());
        }

        Collections.sort(marks);

        System.out.println("Sorted Marks:" + marks);
        return marks;
    }
    // CALCULATING THE MEAN MARK
    public double calculateMean(List<Student> students){
        validateStudents(students);
        double total =0;
        for (Student s : students) {
            total +=s.getMarks();
        }
        return total/students.size();
    }

    // CALCULATING THE MEADIAN MARK
    public  double calculateMedian(List<Student> students) {

         List<Double> marks = getSortedMarks(students);

         int size = marks.size();

        //CASE 1... THE SIZE IS EVEN
         if((size % 2) ==0) {
             int middle1 = size/2;
             int middle2 = middle1 - 1;

             return (marks.get(middle1) + marks.get(middle2)) /2.0;
         } // CASE 2... THE SIZE IS ODD
         else {
             int middle = (size )/2;
             return marks.get(middle);
         }
    }

    // CALCULATING THE STANDARD DEVIATION
    public double CalculateSD(List<Student> students) {
        validateStudents(students);
        double mean = calculateMean(students);
        double squaredDifference = 0;

        for(Student s : students) {
            double difference = s.getMarks() - mean ;
            squaredDifference += difference * difference ;
        }
        // Calculate the variance
        double variance = squaredDifference /students.size();
        double sd = Math.sqrt(variance);
        return sd;
    }

    //GETTING THE HIGHEST MARK

    public double highestMark(List<Student> students) {
        List<Double> marks = getSortedMarks(students);
        return marks.get(marks.size()-1);
    }
    // GETTING THE LOWEST MARKS
    public double lowestMark(List<Student> students) {
        List<Double> marks = getSortedMarks(students);
        return marks.get(0);
    }

    public double passRate(List<Student> students) {
        validateStudents(students);

        int passStudent =0;
        for (Student s : students) {
            if(s.getMarks()>=50) {
                passStudent++;
            }
        }

        double passrate = (double) passStudent/students.size() * 100;
        return passrate;
    }

    // GETTING STATISTICAL SUMMARY

    public void displaySummary(List<Student> students) {
        validateStudents(students);

        System.out.println("#### STUDENTS PERFORMANCE SUMMARY ####");

        System.out.println("TOTAL MARKS: " + students.size());
        System.out.println("MEAN: " + calculateMean(students));
        System.out.println("MEDIAN MARK: " + calculateMedian(students));
        System.out.println("STANDARD DEVIATION: " + CalculateSD(students));
        System.out.println("HIGHEST MARK: " + highestMark(students));
        System.out.println("LOWEST MARK: " + lowestMark(students));
        System.out.println("PASS RATE: " + passRate(students));

        System.out.println("#################################################");
    }

}
