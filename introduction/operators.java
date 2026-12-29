package introduction;

public class operators {
    public static void main(String args[]) {
        // Arithmetic Operators
        System.out.println("ARITHMETIC OPERATORS");

        int solvedThisWeek = 25;
        int solvedLastWeek = 15;

        int total = solvedThisWeek + solvedLastWeek;
        int difference = solvedThisWeek - solvedLastWeek;
        int projected = solvedThisWeek * 4;
        int average = solvedThisWeek / 7;
        int remainder = solvedThisWeek % 7;

        System.out.println("Questions solved this week: " + solvedThisWeek);
        System.out.println("Questions solved last week: " + solvedLastWeek);
        System.out.println("Total: " + total);
        System.out.println("Difference: " + difference);
        System.out.println("Projected: " + projected);
        System.out.println("Average: " + average);
        System.out.println("Remainder: " + remainder);

        // Assignment Operators
        System.out.print("\n");
        System.out.println("ASSIGNMENT OPERATORS");

        int ratingPoints = 100;
        System.out.println("Rating Points: " + ratingPoints);

        ratingPoints += 20;
        System.out.println("Rating Points + 20: " + ratingPoints);

        ratingPoints -= 10;
        System.out.println("Rating Points - 10: " + ratingPoints);

        ratingPoints *= 2;
        System.out.println("Rating Points * 2: " + ratingPoints);

        ratingPoints /= 4;
        System.out.println("Rating Points / 4: " + ratingPoints);

        ratingPoints %= 30;
        System.out.println("Rating Points % 30: " + ratingPoints);

        // Relational Operators
        System.out.print("\n");
        System.out.println("RELATIONAL OPERATORS");

        int currentStreak = 45;
        int targetStreak = 50;

        System.out.println("Current Streak: " + currentStreak);
        System.out.println("Target Streak: " + targetStreak);

        System.out.println("Current > Target: " + (currentStreak > targetStreak));
        System.out.println("Current >= Target: " + (currentStreak >= targetStreak));
        System.out.println("Current < Target: " + (currentStreak < targetStreak));
        System.out.println("Current <= Target: " + (currentStreak <= targetStreak));
        System.out.println("Current == Target: " + (currentStreak == targetStreak));
        System.out.println("Current != Target: " + (currentStreak != targetStreak));

        // Logical Operators
        System.out.print("\n");
        System.out.println("LOGICAL OPERATORS");

        boolean completedBasics = true;
        boolean completedDSA = false;

        System.out.println("Completed Basics: " + completedBasics);
        System.out.println("Completed DSA: " + completedDSA);
        System.out.println("Completed Basics and DSA: " + (completedBasics && completedDSA));
        System.out.println("Completed Basics or DSA: " + (completedBasics || completedDSA));
        System.out.println("Logical Not Operator - Completed DSA: " + (!completedDSA));

        // Unary Operators
        System.out.print("\n");
        System.out.println("UNARY OPERATORS");

        int num = 5;

        System.out.println("Num: " + num);
        System.out.println("Post increment - Num++: " + num++);
        System.out.println("Num: " + num);
        System.out.println("Pre increment - ++Num: " + ++num);
        System.out.println("Num: " + num);
        System.out.println("Post decrement - Num--: " + num--);
        System.out.println("Num: " + num);
        System.out.println("Pre decreemnt - --Num: " + --num);
        System.out.println("Num: " + num);

        // Bitwise Operators
        System.out.print("\n");
        System.out.println("Bitwise Operators");

        int x = 6;      // 110
        int y = 3;      // 011

        System.out.println("x: " + x);
        System.out.println("y: " + y);
        System.out.println("Bitwise AND - x & y: " + (x & y));
        System.out.println("Bitwise OR - x | y: " + (x | y));
        System.out.println("Bitwise NOT - ~x: " + (~x));
        System.out.println("Bitwise XOR - x ^ y: " + (x ^ y));
        System.out.println("Left shift by 1 - y << 1: " + (y << 1));
        System.out.println("Right shift by 2 - x >> 2: " + (x >> 2));

        // Ternary Operator
        System.out.print("\n");
        System.out.println("TERNARY OPERATOR");

        int solvedProblems = 103;

        String level = (solvedProblems >= 80) ? "Basics" : "Intermediate";

        System.out.println("Problems Solved: " + solvedProblems);
        System.out.println("Level: " + level);

        // Instance of Operator
        System.out.print("\n");
        System.out.println("INSTANCEOF OPERATOR");
        String track = "450 Sheet";

        boolean result = track instanceof String;

        System.out.println("track instanceof String: " + result);
    }
}