package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import javax.lang.model.type.ArrayType;
import java.util.ArrayList;
import java.util.Random;

@EqualsAndHashCode
@Getter
@Setter

public class Course {
    private String courseId;
    private String courseName;
    private double credits;
    private Department department;
    private ArrayList<Assignment> assignments;
    private ArrayList<Student> registeredStudents;
    private static int nextId = 1;

    public boolean isAssignmentWeightValid() {
        double sum = 0;

        for (Assignment assignment : assignments) {
            sum += assignment.getWeight();
        }
        return sum == 100;
    }

    public boolean registerStudent(Student student) {
        if (student == null || registeredStudents.contains(student)) {
            return false;
        }
        registeredStudents.add(student);

        for (Assignment assignment : assignments) {
            assignment.getScores().add(null);
        }
        return true;
    }

    public int[] calcStudentsAverage() {
        int[] avgs = new int[assignments.size()];
        for (int i = 0; i < assignments.size(); i++) {
            double sum = 0;
            for (Assignment assignment : assignments) {
                Integer scores = assignment.getScores().get(i);
                if (null != scores) {
                    sum += scores * assignment.getWeight() / 100;
                }
            }
            avgs[i] = (int) (Math.round(sum));
        }
        return avgs;
    }

    public boolean addAssignment(String assignmentName, double weight) {
        Assignment assignment = new Assignment();

        for (Student student : registeredStudents) {
            assignment.getScores().add(null);
        }
        assignments.add(assignment);
        return true;
    }

    public void generateScores() {
        Random random  = new Random();

        for (Assignment assignment : assignments) {
            for(int i = 0; i < registeredStudents.size(); i++){
                assignment.getScores().set(i, random.nextInt(100));
            }
        }
        int[] avgs = calcStudentsAverage();
        }

    public void displayScores() {
        System.out.println("Course: " + courseName + "(" + courseId + ")");
        System.out.printf("%25s", " ");
        for (Assignment assignment : assignments) {
            System.out.printf("%15s", assignment.getAssignmentName());
        }
        System.out.printf("%15s%n", "Final");

        for(Student student : registeredStudents){
            System.out.printf("%15s%n", student.getStudentName());

            for(Assignment assignment : assignments){
                System.out.printf("%15s" , assignment.getScores());
                System.out.printf("%15s", assignment.getWeight());
            }
            System.out.printf("%15s%n", calcStudentsAverage());
        }
        System.out.printf("%25s%n", "Average");
        for(Assignment assignment : assignments){
            System.out.printf("%15d", assignment.calcAssignmentAvg());
        }
        System.out.println();

    }

    public String toSimplifiedString() {
        return "Course id:" + courseId + "\n Course Name:" + courseName + "\n Credits:" + credits + "\n Department:" + department.getDepartmentName();
    }

    @Override
    public String toString() {
        String students = "";
        for (Student student : registeredStudents) {
            students += student.getStudentName() + "," + student.getStudentId() + "," + student.getDepartment().getDepartmentName();
        }

        final StringBuilder sb = new StringBuilder("Course{");
        sb.append("courseId='").append(courseId).append('\'');
        sb.append(", courseName='").append(courseName).append('\'');
        sb.append(", credits=").append(credits);
        sb.append(", department=").append(department);
        sb.append(", assignments=").append(assignments);
        sb.append(", registeredStudents=").append(students);
        sb.append(", assignmentweightvalidity=").append(isAssignmentWeightValid());
        sb.append('}');
        return sb.toString();
    }
}
