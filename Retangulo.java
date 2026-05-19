import java.util.Scanner;
public class Retangulo {
    public double areaRetangulo(double largura, double altura){
        return largura * altura;
    }
    public double perimetroRetangulo(double largura, double altura){
        return 2 * (largura + altura );
    }
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Insira a largura do retangulo");
        double largura = input.nextDouble();
        System.out.println("Insira a altura do retangulo");
        double altura = input.nextDouble();
        Retangulo retangulo = new Retangulo();
        double area = retangulo.areaRetangulo(largura, altura);
        double perimetro = retangulo.perimetroRetangulo(largura, altura);
        System.out.println("A área do retangulo é de: " + area);
         System.out.println("O perimetro do retangulo é de: " + perimetro);
        input.close();
    }
}
