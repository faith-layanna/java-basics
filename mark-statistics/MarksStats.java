import java.util.Scanner;

public class MarksStats {

    public static double readMark(Scanner sc, int index) {

        while (true) {  
            System.out.println("Mark " + index + ": ");
            if (sc.hasNextDouble()) {
                double mark = sc.nextDouble();
                if (mark < 0 || mark > 20) {
                    System.out.println("Out of range.");
                }
                else
                    return mark;
            }
            else {
                System.out.println("Not a number.");
                sc.next();
            }
            
        }
    }
    public static void main(String[] args) {
        
        Scanner scan = new Scanner(System.in);

        int n;
        do {
            System.out.print("How many marks? ");
            n = scan.nextInt();
        } while (n <= 0);

        double[] marks = new double[n];

        for(int i = 0; i < n; i++) {
            marks[i] = readMark(scan, i);
        }

        // Setting all the counters.
        double lowest = marks[0];
        double highest = marks[0];
        double total = 0;
        int countPass = 0;

        // Determining the sum of all the marks, lowest, highest, and the number of students who passed.
        for (int i = 0; i < n; i++) {
            total += marks[i];
            if (lowest > marks[i])
                lowest = marks[i];
            if (highest < marks[i])
                highest = marks[i];
            if (marks[i] >= 10)
                countPass++;
        }

        // Calculating average from total.
        double average = total / n;

        // Print all the results.
        System.out.println("Average: " + average);
        System.out.println("Highest: " + highest + "    Lowest: " + lowest);
        System.out.println("Marks >= 10: " + countPass + " out of " + n);
        System.out.print("Class result: ");
        if (average < 10)
            System.out.println("FAIL");
        else
            System.out.println("PASS");

        scan.close();
    }
    
}
