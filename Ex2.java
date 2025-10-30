//Gustavo Pereia da Silva
import java.util.Scanner;

public class Ex2 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int[] numeros = new int[10];

        System.out.println("Digite 10 números:");

        
        for (int i = 0; i < 10; i++) {
            numeros[i] = leitor.nextInt();
        }

        System.out.println("Números pares:");
       
        for (int i = 0; i < 10; i++) {
            if (numeros[i] % 2 == 0) {
                System.out.print(numeros[i] + " ");
            }
        }

        System.out.println("\nNúmeros ímpares:");
        
        for (int i = 0; i < 10; i++) {
            if (numeros[i] % 2 != 0) {
                System.out.print(numeros[i] + " ");
            }
        }

        leitor.close();
    }
}


