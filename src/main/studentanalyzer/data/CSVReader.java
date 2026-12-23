/* READS THE EXCEL FILE WITH STUDENT INFORMATION
CHECKS IF THE INFORMATION IS VALID
AND CONVERTS THE STUDENT INFORMATION TO A STUDENT OBJECT
*/
package main.studentanalyzer.data;

import main.studentanalyzer.model.Student;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CSVReader {
    public List<Student> readStudentInfo(String path){

        //a list that stores all the valid students records
        List<Student> students = new ArrayList<>();

        try(BufferedReader reader=
                new BufferedReader(new FileReader(path))) {

           String line;
           boolean lineskipped = false;
           int linenumber = 0;

            while ((line= reader.readLine())!=null) {

                linenumber++;

                //Skip blank line
                if (line.trim().isEmpty()) {
                    continue;
                }

                // skip the first non empty row
                if(!lineskipped) {
                    lineskipped = true;
                    continue;
                }

                String[] data = line.split(",",-1);

                if(data.length !=4) {
                    System.out.println("Invalid row ant line " + linenumber);
                    continue;
                }

                try {
                    String name = data[0].trim();
                    int studentID = Integer.parseInt(data[1].trim());
                    double marks = Double.parseDouble(data[2].trim());
                    double studyHours = Double.parseDouble(data[3].trim());

                    if(name.isEmpty()){
                         System.out.println("Missing student name at line  " + linenumber);
                         continue;
                    }

                    if( studentID <= 0) {
                        System.out.println("Invalid student ID at line " + linenumber);
                        continue;
                    }

                    if (!Double.isFinite(marks) || marks <0 || marks>100) {
                        System.out.println("Invalid marks at line " + linenumber);
                        continue;
                    }

                    if (!Double.isFinite(studyHours) || studyHours<0) {
                        System.out.println("Invalid study hours " + linenumber);
                        continue;
                    }


                    Student student = new Student(name, studentID, marks, studyHours);

                    students.add(student);
                }  catch (NumberFormatException e) {
                    System.out.println("Invalid number at line " + linenumber);
                }
            }

            if (!lineskipped) {
                System.out.println("CSV file is empty or has no header.");
            }

            if (students.isEmpty() && lineskipped) {
                System.out.println("No valid student records found.");
            }
        } catch (IOException e) {
            System.out.println("Error reading CSV file " + e.getMessage());
        }


        return students;
    }
}
