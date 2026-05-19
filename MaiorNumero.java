import java.util.Scanner;
public class MaiorNumero {
    public static void main(String[] args){
        int[] numeros = new int[10];
        Scanner input = new Scanner(System.in);
        for (int i = 0; i < numeros.length; i++){
            System.out.println("Insira 10 numeros inteiros");
         numeros[i] = input.nextInt();
        }

        int maior = numeros[0];
        System.out.println("Números digitados: ");

        for( int i = 0; i < numeros.length; i++){
             System.out.print(numeros[i] + ", "); 
        }
        System.out.println();

       for (int i = 0; i < numeros.length; i++){
        if (numeros[i] > maior){
            maior = numeros[i];
        }
       }
       System.out.println("Maior número da sequência " + maior);
        input.close();
        
    }
}
