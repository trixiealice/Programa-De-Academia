import java.util.Scanner;

public class CalculadoraIMC {

    static double peso;
    static double altura;
    static String nomeAluno;
    static double imc;
    static String status;


    public void receberDadosIMC() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Carregando dados...");

        System.out.println("DIGITE O SEU NOME: ");
        nomeAluno = scanner.nextLine();

        System.out.println("DIGITE SEU PESO (EM KG): ");
        peso = scanner.nextDouble();

        System.out.println("DIGITE SUA ALTURA (EM METROS)");
        altura = scanner.nextDouble();

        calcularImc();

    }

    public void calcularImc() {
        double alturaAoQuadrado = altura * altura;
        imc = peso / alturaAoQuadrado;

        exibirResultados();
    }

    public void exibirResultados() {
        String imcComDoisDecimais = String.format("%.2f", imc);
        System.out.println(" ***** EXIBINDO RESULTADOS ***** ");
        System.out.println("NOME DO ALUNO: " + nomeAluno);
        System.out.println("IMC CALCULADO: " + imcComDoisDecimais);
        System.out.println("STATUS: ");

        classificarStatus();
    }

    public void classificarStatus() {
        if (imc < 18.5) {
            System.out.println("ABAIXO DO PESO :( ");
        } else if (imc >= 18.6 && imc <= 25) {
            System.out.println("PESO NORMAL :D ");
        } else if (imc >= 25 && imc <= 30) {
            System.out.println("SOBREPESO :( ");
        } else if (imc >= 30 && imc <= 35) {
            System.out.println("OBESIDADE GRAU 1 :/ ");
        } else if (imc >= 35 && imc <= 40) {
            System.out.println("OBESIDADE GRAU 2 (SEVERA) :/ ");
        } else {
            System.out.println("OBESIDADE GRAU 3 (MORBIDA) :/ ");
        }

    }
}

