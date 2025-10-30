//Gustavo Pereira da Silva
import java.util.Scanner;
public class Ex1 {
    public static void main(String[] args) {
       
        Scanner entrada = new Scanner(System.in);
        int[] numeros  = new int[10];
        for (int i = 0; i < 10; i++){
            System.out.println("Digite o número " + ( i + 1));
            numeros[i] = entrada.nextInt();
            
        }

        System.out.println("imprimindo os elementos do vetor");
        for (int i = 0; i<10; i++){
            System.out.println("numero: " + (i + 1) + " = " + numeros[i]);
             
        }
         
             entrada.close();
        
    }
}

