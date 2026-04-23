import java.util.Scanner;

//TIP Para <b>executar</b> o código, pressione <shortcut actionId="Run"/> ou
// clique no ícone <icon src="AllIcons.Actions.Execute"/> no gutter.
public class Main {
    public  static int Maior(int primeiroNumero,int segundoNumero, int terceiroNumero){


        int maiorNumero = 0;
        if(primeiroNumero>segundoNumero && primeiroNumero> terceiroNumero){
            maiorNumero = primeiroNumero;
        } else if (segundoNumero > primeiroNumero && segundoNumero> terceiroNumero) {
            maiorNumero = segundoNumero;
        } else if (terceiroNumero> primeiroNumero && terceiroNumero> segundoNumero) {
            maiorNumero = terceiroNumero;
        }

        return maiorNumero;
    }


    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("digite o priemiro numero");
        int primeiroNumero = scan.nextInt();
        System.out.println("digite o segundo numero");
        int segundoNumero = scan.nextInt();
        System.out.println("digite o segundo numero");
        int terceiroNumero = scan.nextInt();

        int maiorNumero = Maior(primeiroNumero,segundoNumero, terceiroNumero);
        System.out.println("o maior numero entre eles é " + maiorNumero);
    }
}