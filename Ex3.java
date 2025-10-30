//Gustavo Pereira da Silva
import java.util.Scanner;
public class Ex3 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner (System.in);
        String[] nomes = new String [5];

        for (int i = 0; i < 5;i++){
        System.out.println("Digite Nomes " + (i + 1) + ":" );
        nomes[i] = leitor.nextLine();
        }

        for (int i = 4; i >= 0;i--){
            System.out.println("Digite Nomes " + nomes[i] + ":" );
        }

    
        System.out.println("\n -- Primeiro Número e Último Nome --  ");
       
        System.out.println("Primeiro Nome: " + nomes [0]);
        System.out.println("Último Nome: " + nomes[ nomes.length - 1]);




        
    
            
    
        
    
    
    
    
    
    
    
    
    }
}