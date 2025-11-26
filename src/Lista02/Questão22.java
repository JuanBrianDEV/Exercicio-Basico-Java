package Lista02;

import java.util.Scanner;

public class Questão22 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int numero;
        int A = 0 ,B = 0;

        System.out.println("Digite o primeiro numero: ");
        numero = input.nextInt();

        if (numero >= 0){
            A = numero;
        }

        else {
            B = numero;
        }

        System.out.println("Valor armazenado em A: " + A);
        System.out.println("Valor armazenado em B: " + B);
    }
}
