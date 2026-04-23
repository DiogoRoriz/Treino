import java.util.Scanner;

//TIP Para <b>executar</b> o código, pressione <shortcut actionId="Run"/> ou
// clique no ícone <icon src="AllIcons.Actions.Execute"/> no gutter.
public class Main {

    public static double Adicionais(int horasTrabalhadas, double salarioBruto){
        double resultadoAdicional = 0;

        if(horasTrabalhadas>160){
            double adicional = salarioBruto/horasTrabalhadas;
             double horasExcedentes = (horasTrabalhadas- 160)  ;
             double adicionaltotal = adicional+(adicional*0.5) ;
             resultadoAdicional = adicionaltotal*horasExcedentes;
        }
        return resultadoAdicional;
    }

    public static double Descontos( double salarioBruto){
        double resultadoDesconto = 0;

        if(salarioBruto >= 800  && salarioBruto <= 1600){
            double impostoRenda = salarioBruto *0.08;
            double encargos = salarioBruto * 0.05;
            resultadoDesconto = impostoRenda + encargos;
        }
        if( salarioBruto>1600){
            double impostoRenda = salarioBruto *0.15;
            double encargos = salarioBruto * 0.07;
            resultadoDesconto = impostoRenda + encargos;
        }
        return resultadoDesconto;
    }

    public static double Salarioliquido(double salarioBruto, int horasTrabalhadas){

        double adicionais = Adicionais(horasTrabalhadas,salarioBruto);
        double descontos = - Descontos(salarioBruto);


        double resultado = ((salarioBruto + adicionais)  + descontos);


       return resultado;
    }


    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Qual o seu salario bruto mensal? (Só digitar valores Positivos)");
        double salarioBruto = scan.nextDouble();
        System.out.println("Quantas horas voce trabalhou este mes? ( Digitar apenas valores positivos!");
        int horasTrabalhadas = scan.nextInt();
        System.out.println("quantos filhos voce tem?");
        int QTDfilhos = scan.nextInt();

    double salarioLiquido = Salarioliquido(salarioBruto,horasTrabalhadas);

    if (QTDfilhos>0){
        salarioLiquido = salarioLiquido + (QTDfilhos*550);
    }
        System.out.println(" salario equivalente a: " +salarioLiquido );
    }
}