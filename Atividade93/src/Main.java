import java.util.Scanner;

//TIP Para <b>executar</b> o código, pressione <shortcut actionId="Run"/> ou
// clique no ícone <icon src="AllIcons.Actions.Execute"/> no gutter.
public class Main {

    public static void Contador(int inicio, int fim, int incremento){



       if(inicio<fim) {
           for (inicio = inicio; inicio <= fim; inicio += incremento) {
               System.out.print(inicio + ">");
           }
       } else if (inicio>fim) {
           for (inicio = inicio; inicio >= fim; inicio -= incremento) {
               System.out.print(inicio + ">");
           }
       }
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Digite o numero que deva começar");
        int inicio = scan.nextInt();
        System.out.println("Digite o numero que ele deva terminar");
        int fim = scan.nextInt();
        System.out.println("Digite o Incremento");
        int incremento = scan.nextInt();

        Contador(inicio,fim,incremento);

    }
}