package Lista02;

import java.util.Scanner;

public class Questão14 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int num1, num2, difereça,maior,menor;

        System.out.println("Digite o primeiro numero: ");
        num1 = input.nextInt();

        System.out.println("Digite o segundo numero: ");
        num2 = input.nextInt();


        if (num1 > num2) {
            maior = num1;
            menor = num2;
        } else {
            maior = num2;
            menor = num1;
        }

        difereça = maior - menor;


        System.out.println("A diferença do maior para o menor é de: " + difereça);












    }
}
