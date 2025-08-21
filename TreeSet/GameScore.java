package Assignment6.TreeSet;

import java.util.TreeSet;
//Use TreeSet to store integers (e.g., scores of a game).
//o Insert unsorted and duplicate values.
//o Display the sorted result.
//o What happens when a null is added?
public class GameScore {
    public static void main(String[] args) {

        TreeSet<Integer> score = new TreeSet<>();

        score.add(30);
        score.add(80);
        score.add(30);
        score.add(90);
        score.add(40);
        score.add(50);

        System.out.println("Game Score: "+ score);
    }
}
