import java.util.Scanner;

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        int age = 0;
        String trash = "";

        System.out.println("Please enter your age: ");
        if (in.hasNextInt())
        {
            age = in.nextInt();
            in.nextLine();

            if (age >= 21)
            {
                System.out.println("You get a wristband!");
            }

        }
        else
        {
            trash = in.nextLine();
            System.out.println("You have entered an invalid age: " + trash);
            System.out.println("Please run the program again and enter a valid age");
            System.exit(0);
        }
    }