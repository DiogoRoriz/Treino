import java.util.Scanner;

//TIP Para <b>executar</b> o código, pressione <shortcut actionId="Run"/> ou
// clique no ícone <icon src="AllIcons.Actions.Execute"/> no gutter.
public class Main {

    public  static void Verificacao(int primeiroNumero,int segundoNumero){


         int maiorNumero = 0;
         if(primeiroNumero>segundoNumero){
             maiorNumero = primeiroNumero;
         } else if (segundoNumero > primeiroNumero) {
             maiorNumero = segundoNumero;
         }
        System.out.println("o maior numero é "+ maiorNumero);
    }


    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int primeiroNumero = 0;
        int segundoNumero = 0;


        System.out.println("digite o priemiro numero");
        primeiroNumero = scan.nextInt();
        System.out.println("digite o segundo numero");
        segundoNumero = scan.nextInt();

        Verificacao(primeiroNumero,segundoNumero);

    }
}