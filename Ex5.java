//Gustavo Pereira da Silva
import java.util.Scanner;

public class Ex5 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.print("Digite o tamanho dos vetores: ");
        int n = leitor.nextInt();

        int[] A = new int[n];
        int[] B = new int[n];
        int[] C = new int[n];

        
        for (int i = 0; i < n; i++) {
            System.out.print("Digite o elemento " + (i + 1) + " do vetor A: ");
            A[i] = leitor.nextInt();
        }

        
        for (int i = 0; i < n; i++) {
            System.out.print("Digite o elemento " + (i + 1) + " do vetor B: ");
            B[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            C[i] = A[i] - B[i];
        }

        
        System.out.println("Vetor C (A - B):");
        for (int i = 0; i < n; i++) {
            System.out.println(C[i]);
        }

        leitor.close();
    }
}
