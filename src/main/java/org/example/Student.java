package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
@EqualsAndHashCode
@Getter
@Setter

public class Student {
    private String studentId;
    private String studentName;
    private Gender gender;
    private Address address;
    private Department department;
    private ArrayList<Course> registeredCourses;
    private static int nextId = 1;

    public enum Gender {
        MALE, FEMALE
    }

    public boolean registerCourse(Course course) {
        if (registeredCourses.contains(course)) {
            return false;
        } else {
            registeredCourses.add(course);
            course.getRegisteredStudents().add(this);
        }
        for (Assignment assignment : course.getAssignments()) {
            assignment.getScores().add(null);
        }
        return true;

    }

    public boolean dropCourse(Course course) {
        if (!registeredCourses.contains(course)) {
            return false;
        }
        registeredCourses.remove(course);
        course.getRegisteredStudents().remove(this);

        return true;
    }

    public String toSimplifiedString() {
        return studentId + ", " + studentName + ", " + department.getDepartmentName();
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Student{");
        sb.append("studentId='").append(studentId).append('\'');
        sb.append(", studentName='").append(studentName).append('\'');
        sb.append(", gender=").append(gender);
        sb.append(", address=").append(address);
        sb.append(", department=").append(department);
        sb.append(", registeredCourses=").append(registeredCourses);
        sb.append('}');
        for (Course course : registeredCourses) {
            sb.append(", courseId=").append(course.getCourseId());
            sb.append(", courseName=").append(course.getCourseName());
            sb.append(", departmentName=").append(course.getDepartment().getDepartmentName());
        }
        return sb.toString();
    }
}
