import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        clearConsole();
        System.out.print("My name is: ");
        String name = input.nextLine();
        System.out.print("My age: ");
        int age = input.nextInt();

        clearConsole();
        System.out.println("Greeting #1");
        printGreeting();

        System.out.println();
        System.out.println("Greeting #2");
        printGreeting(name);

        System.out.println();
        System.out.println("Greeting #3");
        printGreeting(name, age);

    }

    public static void clearConsole() {
        for (int n = 0; n < 20; n++) {
            System.out.println();
        }
    }

    public static void printGreeting() {
        System.out.println("Hi! \uD83D\uDE01\t");
    }

    public static void printGreeting(String name) {
        System.out.println("Hello, " + name + "! \uD83E\uDD29");
    }

    public static void printGreeting(String name, int age){
        System.out.println("Nice to meet you, " + name + "!");
        System.out.println("Fun fact: you are " + age + " years old! \uD83E\uDEE8");
    }
}