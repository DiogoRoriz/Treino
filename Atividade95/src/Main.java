import java.util.Scanner;

//TIP Para <b>executar</b> o código, pressione <shortcut actionId="Run"/> ou
// clique no ícone <icon src="AllIcons.Actions.Execute"/> no gutter.
public class Main {
    public static int Somar(int primeroNumero, int segundoNumero){
        int soma = primeroNumero+segundoNumero;
        return  soma;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("digite o primeiro numero");
        int primeiroNumero = scan.nextInt();
        System.out.println("digite o segundo numero");
        int segundoNumero = scan.nextInt();

        int soma = Somar(primeiroNumero,segundoNumero);

        System.out.println("o resultado da soma foi: "+ soma);
    }
}