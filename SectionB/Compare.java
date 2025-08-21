package Assignment6.SectionB;


import java.util.*;

//Design a program to compare the performance of HashSet, LinkedHashSet,
//and TreeSet
//o Insert 10,000 random integers in each set.
//o Measure and display the time taken for:
// Insertion
// Search (e.g., check if 5000 is present)
// Deletion
public class Compare {
    public static void main(String[] args) {
        Random rand = new Random();
        List<Integer> numbers = new ArrayList<>();


        for (int i = 0; i < 10000; i++) {
            numbers.add(rand.nextInt(20000));
        }
        numbers.add(5000);


        HashSet<Integer> hashSet = new HashSet<>();
        long start = System.nanoTime();
        hashSet.addAll(numbers);
        long end = System.nanoTime();
        System.out.println("HashSet Insert: " + (end - start) + " ns");

        start = System.nanoTime();
        hashSet.contains(5000);
        end = System.nanoTime();
        System.out.println("HashSet Search: " + (end - start) + " ns");

        start = System.nanoTime();
        hashSet.remove(5000);
        end = System.nanoTime();
        System.out.println("HashSet Delete: " + (end - start) + " ns\n");


        LinkedHashSet<Integer> linkedSet = new LinkedHashSet<>();
        start = System.nanoTime();
        linkedSet.addAll(numbers);
        end = System.nanoTime();
        System.out.println("LinkedHashSet Insert: " + (end - start) + " ns");

        start = System.nanoTime();
        linkedSet.contains(5000);
        end = System.nanoTime();
        System.out.println("LinkedHashSet Search: " + (end - start) + " ns");

        start = System.nanoTime();
        linkedSet.remove(5000);
        end = System.nanoTime();
        System.out.println("LinkedHashSet Delete: " + (end - start) + " ns\n");


        TreeSet<Integer> treeSet = new TreeSet<>();
        start = System.nanoTime();
        treeSet.addAll(numbers);
        end = System.nanoTime();
        System.out.println("TreeSet Insert: " + (end - start) + " ns");

        start = System.nanoTime();
        treeSet.contains(5000);
        end = System.nanoTime();
        System.out.println("TreeSet Search: " + (end - start) + " ns");

        start = System.nanoTime();
        treeSet.remove(5000);
        end = System.nanoTime();
        System.out.println("TreeSet Delete: " + (end - start) + " ns");
    }
}
