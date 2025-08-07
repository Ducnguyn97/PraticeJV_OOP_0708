package Rectangle;

import java.util.Scanner;

public class app {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the width");
        double width = Double.parseDouble(scanner.nextLine());
        System.out.println("Enter the height");
        double height = Double.parseDouble(scanner.nextLine());
    Rectangle rectangle = new Rectangle(width,height);
        System.out.println( rectangle.Display());
    }
}
