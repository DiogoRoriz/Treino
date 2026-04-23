import java.util.Scanner;

//TIP Para <b>executar</b> o código, pressione <shortcut actionId="Run"/> ou
// clique no ícone <icon src="AllIcons.Actions.Execute"/> no gutter.
public class Main {
    public static int Somar(int primeroNumero, int segundoNumero){
        int soma = primeroNumero+segundoNumero;
        int media = soma/2;
        return media;
    }

    public static String Situacao(int media){
       String situacao = "";
        if(media>7){
            situacao = "APROVADO";
        }
        if(media < 7){
            situacao = "REPROVADO";
        }
        if (media == 7){
            situacao = "Recuperação";
        }
        return situacao;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("digite o primeiro numero");
        int primeiroNumero = scan.nextInt();
        System.out.println("digite o segundo numero");
        int segundoNumero = scan.nextInt();

        int media = Somar(primeiroNumero,segundoNumero);
        String situacao= Situacao(media);


        System.out.println("a media do aluno foi "+ media + " e ele está " + situacao);

    }
}