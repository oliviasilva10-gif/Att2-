import java.util.Scanner;
public class Menu {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("---- Menu ----");
        System.out.println("1- Cadastrar  ");
        System.out.println("2- Consultar  ");
        System.out.println("3- Atualizar  ");
        System.out.println("4- Excluir    ");

        System.out.println("Escolha uma opção: ");
        int opicao = input.nextInt();
        switch (opicao) {
            case 1:
                System.out.println("Fazendo cadastro");
                break;
            case 2:
                System.out.println("Consultando cadastro");
                break;
            case 3:
                System.out.println("Atualizando cadastro");
                break;
            case 4:
                System.out.println("Excluindo cadastro");
                break;
        
            default:
                System.out.println("Opção inválida");
                break;
        }
        input.close();
    }
    }