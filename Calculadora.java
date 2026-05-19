import java.util.Scanner;
public class Calculadora{
    public double somar(double a, double b){
        return a + b;
    }
    public double subtrair(double a, double b){
        return a - b;
    }
    public double multiplicar(double a, double b){
        return a * b;
    }
    public double dividir(double a, double b){
        if (b == 0){
           return 0;
        }
        else{
            return a / b;
        }
    }
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println(" ----  Menu  ---- ");
        System.out.println("+ para somar      ");
        System.out.println("- para subtrair   ");
        System.out.println("* para multiplicar");
        System.out.println("/ para dividir    ");

        System.out.println("Digite o valor a: ");
        double a = input.nextDouble();
        System.out.println("Escolha uma operação: ");
        char operacao = input.next().charAt(0);
        System.out.println("Digite valor b: ");
        double b = input.nextDouble();
        Calculadora calculadora = new Calculadora();
        switch (operacao) {
            case '+':
                double resultado1 = calculadora.somar(a, b);
                System.out.println( a + " + " + b + " = " + resultado1);
                break;
            case '-':
                 double resultado2 = calculadora.subtrair(a, b);
                 System.out.println(a + " - " + b + " = " + resultado2);
                break;
            case '*':
                double resultado3 = calculadora.multiplicar(a, b);
                 System.out.println(a + " * " + b + " = " + resultado3);
                break;
            case '/':
                double resultado4 = calculadora.dividir(a, b);
                 System.out.println(a + " / " + b + " = " + resultado4);
                 break;

            default:
                System.out.println("Operação inválida");
                break;
        }
        input.close();
    }
}
