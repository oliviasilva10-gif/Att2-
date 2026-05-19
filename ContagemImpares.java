import java.util.Scanner;
public class ContagemImpares {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Insira o numero de inicio: ");
        int inicio = input.nextInt();
        System.out.println("Insira número de final: ");
        int finalN = input.nextInt();
        int contador = 0;
        int i = inicio;
        while (i <= finalN) {
            if (i % 2 != 0){
                contador += 1;
            }
            i += 1;
        }
            System.out.println("A quantidade de números impares entre " + inicio + " e " + finalN + " é de: " + contador);
        input.close();
    }
}
