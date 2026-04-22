import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

    int somatorioPA = 0;


        System.out.println("digite a primeiro numero");
        int inicioPA = scan.nextInt();
        System.out.println("digite a razao");
        int razaoPA = scan.nextInt();

    int PA= inicioPA;

    for(int contagem=0; contagem<10; contagem++){
        System.out.println( PA +",");

        int soma = PA + razaoPA;
        PA = soma;
        somatorioPA= PA + somatorioPA;
    }
        System.out.println(somatorioPA);
    }
}