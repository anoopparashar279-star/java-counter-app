import java.util.Scanner;

public class CounterApp {

    public static void main(String[] args) {

        Counter counter = new Counter();

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("\nCurrent count: " + counter.getCount());

            System.out.println("1. Increment");
            System.out.println("2. Decrement");
            System.out.println("3. Reset");
            System.out.println("4. Exit");

            System.out.print("Choose option: ");

            int choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    counter.increment();
                    break;

                case 2:
                    counter.decrement();
                    break;

                case 3:
                    counter.reset();
                    break;

                case 4:
                    System.out.println("Exiting...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid option: Choose from 1-4");
            }
        }
    }
}
