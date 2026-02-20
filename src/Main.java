/* //Problem1test
public class Main {
    public static void main(String[] args) {
        LibraryBook book1 = new LibraryBook();
        book1.setBookTitle("Java Programming\n");
        book1.setAuthor("John Smith\n");
        book1.setPages(600);
        System.out.println();
        System.out.println("Book 1: \n" + book1.toString());

        LibraryBook book2 = new LibraryBook();
        book2.setBookTitle("Short Story\n");
        book2.setAuthor("Jane Doe\n");
        book2.setPages(-50);
        System.out.println();
        System.out.println("Book 2 (after negative pages attempt): \n" + book2.toString());
    }
}
 */
/* //Problem2test
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Sensor[] sensors = new Sensor[5];
        double total = 0;

        for (int i = 0; i < sensors.length; i++) {
            System.out.print("Enter location for sensor " + (i + 1) + ": ");
            String loc = input.next();
            System.out.print("Enter reading for sensor " + (i + 1) + ": ");
            double read = input.nextDouble();

            sensors[i] = new Sensor(loc, read);
            total += sensors[i].reading;
        }

        double average = total / sensors.length;
        System.out.println("Average temperature reading: " + average);
    }
}
 */
/*//Problem3test
public class Main {
    public static void main(String[] args) {
        StepCounter userA = new StepCounter();
        StepCounter userB = new StepCounter();

        userA.walk(1000);
        userB.walk(2500);

        System.out.println("User A Individual Steps: " + userA.getIndividualSteps());
        System.out.println("User B Individual Steps: " + userB.getIndividualSteps());
        System.out.println("Shared Global Total: " + StepCounter.totalStepsAllUsers);

        StepCounter.resetGlobalSteps();
        System.out.println("Global Total after reset: " + StepCounter.totalStepsAllUsers);
    }
}
 */
/*//Problem4
class PerformanceTest {
    public static void main(String[] args) {
        MathTool tool = new MathTool();
        StopWatch watch = new StopWatch();
        int iterations = 1000000;
        int targetNumber = 20;

        watch.start();
        for (int i = 0; i < iterations; i++) {
            tool.factorialRecursive(targetNumber);
        }
        watch.stop();
        System.out.println("Recursion (1 million times): " + watch.getElapsedTime() + " ms");

        watch.start();
        for (int i = 0; i < iterations; i++) {
            tool.factorialIterative(targetNumber);
        }
        watch.stop();
        System.out.println("Iteration (1 million times): " + watch.getElapsedTime() + " ms");
    }
}
 */
