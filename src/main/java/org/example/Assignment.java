package org.example;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Random;

@Getter

public class Assignment {
    private String assignmentId;
    private String assignmentName;
    private double weight;
    private ArrayList<Integer> scores;
    private static int nextId = 1;

    public double calcAssignmentAvg() {
        if (scores.isEmpty()) {
            return 0;
        }
        int sum = 0;
        for (int score: scores)  {
            sum += score;
        }
        return sum / scores.size();
    }

    public void generateRandomScore() {
        Random random = new Random();

        int score = 0;
        for (int i = 0; i < scores.size(); i++) {
            int num = random.nextInt(11);
            score = 0;

            switch (num) {
                case 0 -> score = random.nextInt(60);
                case 1 -> score = random.nextInt(60, 70);
                case 2 -> score = random.nextInt(60, 70);
                case 3, 4 -> score = random.nextInt(70, 80);
                case 5, 6, 7, 8 -> score = random.nextInt(80, 90);
                case 9, 10 -> score = random.nextInt(90, 100);
            }
        }

    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Assignment{");
        sb.append("assignmentId='").append(assignmentId).append('\'');
        sb.append(", assignmentName='").append(assignmentName).append('\'');
        sb.append(", weight=").append(weight);
        sb.append('}');
        return sb.toString();
    }
}
