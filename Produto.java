import java.util.Scanner;
public class Produto {
    public  double valorTotal(double preco, int quantidade){
        return preco * quantidade;
    }
    public void descricao(String nome, double preco, int quantidade, double total){
        System.out.println("        Descrição do produto:       ");
        System.out.println("Nome do produto: " + nome);
        System.out.println("Valor unitario do produto: " + preco);
        System.out.println("Quantidade do produto em estoque: " + quantidade);
        System.out.println("Valor total do produto em estoque: " + total);
    }
   public static void main(String [] args){
    Scanner input = new Scanner(System.in);
    System.out.println("Nome do produto: ");
    String nome = input.next();

    System.out.println("Preço unitario: ");
    double preco = input.nextDouble();

    System.out.println("Quantidade em estoque: ");
    int quantidade = input.nextInt();

    Produto teste = new Produto();

    double total = teste.valorTotal(preco, quantidade);
    teste.descricao(nome, preco, quantidade, total);
      input.close();
}
}