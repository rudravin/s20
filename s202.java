import java.util.Scanner;
class Addition {
    public int add(int a, int b) {
        return a + b;
    }
    public float subtract(float a, float b) {
        return a - b;
    }
}
class Maximum {
    public int max(int a, int b) {
        return (a > b) ? a : b;
    }
}
public class s202{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Addition add = new Addition();
        Maximum max = new Maximum();

        System.out.print("Enter two integers for addition: ");
        int x = sc.nextInt();
        int y = sc.nextInt();
        System.out.println("Sum: " + add.add(x, y));

        System.out.print("Enter two float values for subtraction: ");
        float f1 = sc.nextFloat();
        float f2 = sc.nextFloat();
        System.out.println("Difference: " + add.subtract(f1, f2));

        System.out.print("Enter two integers to find maximum: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("Maximum: " + max.max(a, b));

        sc.close();
    }
}
