import java.util.Scanner;

//TIP Para <b>executar</b> o código, pressione <shortcut actionId="Run"/> ou
// clique no ícone <icon src="AllIcons.Actions.Execute"/> no gutter.
public class Main {
   public static int SuperSomador (int primerioNumero,int segundoNumero){
     int soma = 0;
         for(primerioNumero = primerioNumero; primerioNumero<=segundoNumero; primerioNumero++ ) {
             soma = primerioNumero + soma;
         }
   return soma;
   }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("digite o priemiro numero");
        int primeiroNumero = scan.nextInt();
        System.out.println("digite o segundo numero");
        int segundoNumero = scan.nextInt();

        int resultado= SuperSomador(primeiroNumero,segundoNumero);

        System.out.println(resultado);
    }
}