import java.util.Scanner;

//TIP Para <b>executar</b> o código, pressione <shortcut actionId="Run"/> ou
// clique no ícone <icon src="AllIcons.Actions.Execute"/> no gutter.
public class Main {


       public static  void Verificacao(int numeroParOuImpar){
            String resultado = "";
           if(numeroParOuImpar % 2 == 0 ){
               resultado = "Par";
           } else if (numeroParOuImpar % 2 != 0 ) {
               resultado = "impar";
           }
           System.out.println(resultado);
        }


    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int primeiroNumero = 0;
        System.out.println("digite o numero para verificação");
        primeiroNumero = scan.nextInt();


        Verificacao(primeiroNumero);

    }
}