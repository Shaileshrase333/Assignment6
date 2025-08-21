package Assignment6.LinkedHasSet;

import java.util.LinkedHashSet;
//Implement a LinkedHashSet to store student roll numbers.
//o Insert roll numbers in a random order with some duplicates.
//o Display the output and explain how the order differs from
//HashSet.
public class StudentRollNumber {
    public static void main(String[] args) {
        LinkedHashSet<Integer> roll = new LinkedHashSet<>();

        roll.add(103);
        roll.add(101);
        roll.add(103);
        roll.add(105);
        roll.add(108);
        roll.add(105);

        System.out.println("Student Roll Number: "+ roll);

    }
}
