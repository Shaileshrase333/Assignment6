package Assignment6.SectionB;


import java.util.*;

//4. Write a Java program to remove duplicates from a list of employee
//names using:
//o HashSet
//o LinkedHashSet (to preserve insertion order)

public class EmployeeNames {
    public static void main(String[] args) {
        List<String> employeeNames = Arrays.asList("Abhimanyu", "Shraddha", "Nilesh", "Abhimanyu","Sawara", "Pawan","Nilesh");
        System.out.println("Original List: "+ employeeNames);


        Set<String> uniqueHashSet = new HashSet<>(employeeNames);
        System.out.println("Using HashSet no order: " + uniqueHashSet);

        Set<String> uniqueLinkedHashSet = new LinkedHashSet<>(employeeNames);
        System.out.println("Using LinkedHashSet (insertion order): " + uniqueLinkedHashSet);


    }
}
