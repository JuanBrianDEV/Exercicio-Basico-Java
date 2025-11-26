package Lista02;

import java.util.Scanner;

public class Questão12 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int x, modulo;

        System.out.println("Digite um valor para x: ");
        x = input.nextInt();

        if(x >= 0) {
            modulo = x;
        }

        else {
            modulo = x * - 1;
        }
        System.out.println("O modulo é: " + modulo);
    }
}
