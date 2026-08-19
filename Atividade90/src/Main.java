import java.util.Scanner;


public class Main {

    public static void Somar(int primeroNumero, int segundoNumero){
        int soma = primeroNumero+segundoNumero;
        System.out.println(soma);
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("digite o primeiro numero");
        int primeiroNumero = scan.nextInt();
        System.out.println("digite o segundo numero");
        int segundoNumero = scan.nextInt();

        Somar(primeiroNumero,segundoNumero);
    }
}