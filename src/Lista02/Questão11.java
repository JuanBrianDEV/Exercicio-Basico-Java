package Lista02;

import java.util.Scanner;

public class Questão11 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);


        int A,B,aux;

        System.out.print("Digite o valor de A: ");
        A = input.nextInt();

        System.out.print("Digite o valor de B: ");
        B = input.nextInt();

        aux = A;
        A = B;
        B = aux;

        System.out.println("Valores trocados: "); //usei uma variavel auxiliar igual usamos na linguagem C//
        System.out.println("A: " + A);
        System.out.println("B: " + B);

    }
}
