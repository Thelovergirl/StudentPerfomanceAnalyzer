package main.studentanalyzer.model;

public class Student {
    private String name;
    private int ID;
    private double marks;
    private double studyhours;

    public Student(String name, int ID, double marks, double studyhours) {
        this.name = name;
        this.ID = ID;
        this.marks = marks;
        this.studyhours = studyhours;
    }

    public String getName() {
        return name;
    }

    public int getID() {
        return ID;
    }

    public double getMarks() {
        return marks;
    }

    public double getStudyhours() {
        return studyhours;
    }
}
