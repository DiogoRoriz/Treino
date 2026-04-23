import java.util.Scanner;

//TIP Para <b>executar</b> o código, pressione <shortcut actionId="Run"/> ou
// clique no ícone <icon src="AllIcons.Actions.Execute"/> no gutter.
public class Main {

    public  static void Fibonnaci(int sequencia){
        int finbonacci = 0;
        int N2 = 1;
        int N1 = 0;
        for( int contagem = 0 ; contagem <sequencia; contagem++){
            int soma = N1+N2;
            N2 = soma;
            N1 = finbonacci;
            finbonacci = soma;
            System.out.println(finbonacci);
        }
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("digite quantos termos de fibonnaci deverá aparecer");
        int sequencia = scan.nextInt();

        Fibonnaci(sequencia);
    }
}