package Lista02;

import java.util.Scanner;

public class Questão15 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double nota1, nota2, nota3, nota4, media, novaMedia, notaRecuperacao;

        System.out.print("Digite a primeira nota: ");
        nota1 = input.nextDouble();

        System.out.print("Digite a segunda nota: ");
        nota2 = input.nextDouble();

        System.out.print("Digite a terceira nota: ");
        nota3 = input.nextDouble();

        System.out.print("Digite a quarta nota: ");
        nota4 = input.nextDouble();

        media = (nota1 + nota2 + nota3 + nota4) / 4;

        if (media >= 7) {
            System.out.println("Média: " + media);
            System.out.println("Parabéns, você foi aprovado!");
        } else {
            System.out.println("Média: " + media);
            System.out.print("Digite a nota da recuperação: ");
            notaRecuperacao = input.nextDouble();

            novaMedia = (media + notaRecuperacao) / 2;

            if (novaMedia >= 7) {
                System.out.println("Nova média: " + novaMedia);
                System.out.println("Parabéns, você foi aprovado na recuperação!");
            } else {
                System.out.println("Nova média: " + novaMedia);
                System.out.println("Infelizmente, você foi reprovado.");
            }
        }

    }
}
