import java.util.Arrays;
import java.util.Scanner;

public  class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingresar tamaño de Arrays: ");
        int n = sc.nextInt();
        sc.nextLine();
        if (n >= 3 && n <= 100) {
            int[] numeros;
            numeros = new int[n];
            System.out.println("Ingresar los elementos: ");
            for (int i = 0; i < n; i++) {
                System.out.println("***********************");
                numeros[i] = sc.nextInt();
            }
            System.out.println("El array tiene: "+Arrays.toString(numeros));
        }
    }
}