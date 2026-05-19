
public class ContaBancaria {
   private  String numero;
   private double saldo;
    public ContaBancaria(String numero, double saldo){
        this.numero = numero;
        this.saldo = saldo;
    }
    public void depositar(double valor){
        saldo = saldo + valor;
    }
    public void sacar(double valor){
        if (saldo >= valor ){
            saldo = saldo - valor;
        }
        else{
            System.out.println("Saldo insuficiente");
        }
    }
    public double consultarSaldo(){
        return saldo;
    }
    public static void main(String[] args){
    ContaBancaria conta = new ContaBancaria("1920", 550);
        conta.depositar(200);
        conta.sacar(100);
        System.out.println("Saldo " + conta.consultarSaldo());
        
    }
}
