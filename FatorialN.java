import java.util.Scanner;
public class FatorialN {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Insira valor positivo: ");
        int valor = input.nextInt();
        int fatorial = 1;
        if(valor <= 0){
            System.out.println("Valor inválido");
        }
        else{
        for(int i = valor; i != 0; i--){
            fatorial = fatorial * i;
        }
        System.out.println(fatorial);
    }
       input.close();
    }
}
