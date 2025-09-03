import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in); 

    System.out.println("Enter your name: ");
    String name = input.nextLine();

    System.out.print("Enter your age: ");
    int age = input.nextInt();
    input.nextLine(); 

    System.out.print("Enter a byte: ");
    byte favBite = input.nextByte();
    input.nextLine();
    
    System.out.print("Enter true or false: ");
    boolean headsTails = input.nextBoolean();
    input.nextLine();
    
    System.out.print("Enter a float: ");
    float favFloat = input.nextFloat();
    input.nextLine();
    
    System.out.print("Enter a double: ");
    double favDouble = input.nextDouble();  // fixed type
    input.nextLine();
    
    System.out.print("Enter a short number: ");
    short favShort = input.nextShort();     // fixed type
    input.nextLine();
    
    System.out.print("Enter a long number: ");
    long favLong = input.nextLong();        // fixed type
    input.nextLine();
    
    System.out.println("Name: " + name);
    System.out.println("Age: " + age);
    System.out.println("Byte: " + favBite);
    System.out.println("Boolean: " + headsTails);
    System.out.println("Float: " + favFloat);
    System.out.println("Double: " + favDouble);
    System.out.println("Short: " + favShort);
    System.out.println("Long: " + favLong);

    input.close();
  }
}