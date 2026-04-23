import java.util.Scanner;

//TIP Para <b>executar</b> o código, pressione <shortcut actionId="Run"/> ou
// clique no ícone <icon src="AllIcons.Actions.Execute"/> no gutter.
public class Main {
   public static int Potencia(int base, int expoente){
       int resultado = 1;
       for (int i = 0; i<expoente; i++){
           resultado = resultado *base;
       }

       return resultado;
   }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("me informe a base");
        int base = scan.nextInt();
        System.out.println("me informe o expoente");
        int expoente = scan.nextInt();

        int resultado=Potencia(base,expoente);
        System.out.println(resultado);
    }
}