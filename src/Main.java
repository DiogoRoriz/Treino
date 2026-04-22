//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int finbonacci = 0;
        int N2 = 1;
        int N1 = 0;
        for( int contagem = 1; contagem <=10; contagem++){
            System.out.println(finbonacci);
            int soma = N1+N2;
            N2 = soma;
            N1 = finbonacci;
            finbonacci = soma;
        }
    }
}