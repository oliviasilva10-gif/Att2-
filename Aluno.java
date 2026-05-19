import java.util.Scanner;
public class Aluno{
    public static void  aprovacao(double nota){
        if (nota >= 7){
             System.out.println("Aluno aprovado");
        }
        else {
           System.out.println("Aluno reprovado");
        }
    }
    public static void status(double nota){
        if(nota >= 9){
            System.out.println("Nota A");
        }
        else if (nota >= 7 && nota <= 8.9 ){
            System.out.println("Nota B");
        }
        else {
            System.out.println("Nota C");
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Nota do aluno ");
        double nota = input.nextDouble();
       
        Aluno.status(nota);
        Aluno.aprovacao(nota);
        input.close();
    }
}