//Gustavo Pereira da Silva
import java.util.Scanner;

public class Ex4 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        int[] A = new int[5];
        int[] B = new int[5];

        
        for (int i = 0; i < 5; i++) {
            System.out.print("Digite o " + (i + 1) + "º número inteiro: ");
            A[i] = leitor.nextInt();
        }

        
        for (int i = 0; i < 5; i++) {
            B[i] = A[i] * 3;
        }

        
        System.out.println("Elementos do vetor B (A multiplicado por 3):");
        for (int i = 0; i < 5; i++) {
            System.out.println(B[i]);
        }

        leitor.close();
    }
}
