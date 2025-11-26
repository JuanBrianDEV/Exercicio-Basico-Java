package Lista02;

import java.util.Scanner;

public class Questão19 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double A, B, C;

        System.out.print("Digite o lado A: ");
        A = input.nextDouble();
        System.out.print("Digite o lado B: ");
        B = input.nextDouble();
        System.out.print("Digite o lado C: ");
        C = input.nextDouble();

        if (A < B + C && B < A + C && C < A + B) {

            if (A == B && B == C) {
                System.out.println("Triângulo Equilátero.");
            } else if (A == B || A == C || B == C) {
                System.out.println("Triângulo Isósceles.");
            } else {
                System.out.println("Triângulo Escaleno.");
            }
        } else {
            System.out.println("Os valores fornecidos não formam um triângulo.");
        }

    }
}


        

