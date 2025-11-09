package org.example;

public class HRCalculator {

    public static int calculateMaxHR(int age){
        if(age < 0 || age > 120){
            throw new IllegalArgumentException("Age out of bounds");
        }
        return 220 - age;
    }

    public static String getWorkoutZone(int age, int bpm) {
        int maxHR = calculateMaxHR(age);
        double percentage = (bpm * 100.0) / maxHR;

        if (percentage < 50) return "Very light";
        else if (percentage < 60) return "Light";
        else if (percentage < 70) return "Moderate";
        else if (percentage < 80) return "Hard";
        else if (percentage <= 90) return "Very hard";
        else return "Maximum";
    }
}

