package org.example;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
@Getter

public class Assignment {
    private String assignmentId;
    private String assignmentName;
    private double weight;
    private ArrayList<Integer> scores;
    private static int nextId = 1;

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Assignment{");
        sb.append("assignmentId='").append(assignmentId).append('\'');
        sb.append(", assignmentName='").append(assignmentName).append('\'');
        sb.append(", weight=").append(weight);
        sb.append(", scores=").append(scores);
        sb.append('}');
        return sb.toString();
    }
}
