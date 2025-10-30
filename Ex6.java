// Gustavo Pereira da Silva
import java.util.Scanner;

public class Ex6 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        int[] a = new int[4];
        int[] b = new int[7];
        int[] c = new int[11]; 


        System.out.println(" -- Vetores A --");
        for (int i = 0; i < 4; i++) {
            System.out.println("Digite o elemento " + (i + 1) + " do vetor A: ");
            a[i] = leitor.nextInt();
        }

        System.out.println(" -- Vetores B -- ");
        for (int i = 0; i < 7; i++) {
            System.out.println("Digite o elemento " + (i + 1) + " do vetor B: ");
            b[i] = leitor.nextInt();
        }

       
        for (int i = 0; i < 4; i++) {
            c[i] = a[i];
        }

        
        for (int i = 0; i < 7; i++) {
            c[4 + i] = b[i];
        }

    
        System.out.println("Vetor C (junção de A e B):");
        for (int i = 0; i < 11; i++) {
            System.out.print(c[i] + " ");
        }

        leitor.close();
    }
}
