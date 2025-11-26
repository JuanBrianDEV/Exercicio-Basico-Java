package Lista3;

import java.util.Scanner;
import java.util.Random;

public class Questão23 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int opcao;
        double num1, num2, resultado = 0;

        System.out.println("=== MENU CALCULADORA ===");
        System.out.println("1 - Adição");
        System.out.println("2 - Subtração");
        System.out.println("3 - Multiplicação");
        System.out.println("4 - Divisão");
        System.out.print("Escolha uma opção: ");
        opcao = input.nextInt();

        System.out.print("Digite o primeiro número: ");
        num1 = input.nextDouble();

        System.out.print("Digite o segundo número: ");
        num2 = input.nextDouble();

        switch (opcao) {
            case 1:
                resultado = num1 + num2;
                System.out.println("Resultado da adição: " + resultado);
                break;

            case 2:
                resultado = num1 - num2;
                System.out.println("Resultado da subtração: " + resultado);
                break;

            case 3:
                resultado = num1 * num2;
                System.out.println("Resultado da multiplicação: " + resultado);
                break;

            case 4:
                if (num2 != 0) {
                    resultado = num1 / num2;
                    System.out.println("Resultado da divisão: " + resultado);
                } else {
                    System.out.println("Erro: divisão por zero não é permitida!");
                }
                break;

            default:
                System.out.println("Opção inválida!");
        }

        input.close();
    }
}

