import java.util.Scanner;

//TIP Para <b>executar</b> o código, pressione <shortcut actionId="Run"/> ou
// clique no ícone <icon src="AllIcons.Actions.Execute"/> no gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("digite o primeiro termo da PA");
        int inicioPA = scan.nextInt();
        System.out.println("Digite a razão da PA");
        int razaoPA = scan.nextInt();
        int somaPA= 0;
        int PA = inicioPA;
        for(int contagem = 1; contagem<=10; contagem++){
            System.out.print(PA + ",");
            int soma = inicioPA + razaoPA;
             PA= inicioPA + razaoPA;

            inicioPA = PA;
            somaPA = PA+somaPA;
        }
        System.out.println("\na soma foi de " + somaPA);

    }
}