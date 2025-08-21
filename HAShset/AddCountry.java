package Assignment6.HAShset;

import java.util.HashSet;

//1. Create a HashSet of strings to store country names.
//o Add at least 5 country names, including a duplicate.
//o Display the set.
//o Explain the output order and behavior.
public class AddCountry {
    public static void main(String[] args) {
        HashSet<String> set = new HashSet<>();
        set.add("INDIA");
        set.add("Turkey");
        set.add("Germany");
        set.add("England");
        set.add("India");

        System.out.println(set);
    }
}
