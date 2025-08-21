package Assignment6.SectionB;

import java.util.Scanner;
import java.util.TreeSet;
//Create a program that accepts city names from the user until they
//type exit.
//o Store the city names in a TreeSet.
//o Display the sorted list of unique cities.
public class City {
    public static void main(String[] args) {
            TreeSet<String> cities = new TreeSet<>();
            Scanner sc = new Scanner(System.in);

            System.out.println("Enter city names (type 'exit' to stop):");

            String city;
            while (true) {
                city = sc.nextLine();

                if (city.equalsIgnoreCase("exit")) {
                    break;
                }

                cities.add(city);
            }

            System.out.println("Sorted Unique City Names:");
            for (String c : cities) {
                System.out.println(c);
            }
        }
    }

