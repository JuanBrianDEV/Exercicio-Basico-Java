package Lista02;

import java.util.Scanner;

public class Questão21 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int numero;
        char opcao;

        do {

            System.out.print("Digite um número inteiro: ");
            numero = input.nextInt();

            if (numero > 0) {
                System.out.print("O número é positivo!: ");
            } else if (numero == 0) {
                System.out.println("O número é zero!");
            } else {
                System.out.println("O número é negativo!");
            }

            System.out.print("Deseja continuar? (S/N): ");
            opcao = input.next().toUpperCase().charAt(0);

        } while (opcao == 'S');

        System.out.println("Programa encerrado!");
    }

}

