import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("bán kính: ");
        int r = Integer.parseInt(input.nextLine());

        final float PI = 3.14f;

        System.out.printf("Diện tích: %.2f", PI * r * r);
    }
}
