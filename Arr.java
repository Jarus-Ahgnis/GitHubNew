import java.util.Scanner;
import java.util.*;

class Arr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[10];
        System.out.println("Enter 10 Integers: ");
        for (int i = 0; i < 10; i++) a[i] = sc.nextInt();

        System.out.println("The Numbers are: ");
        for (int i = 0; i < 10; i++) System.out.print(a[i] + " ");
    }
}
