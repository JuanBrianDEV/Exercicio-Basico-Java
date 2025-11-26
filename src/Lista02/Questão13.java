package Lista02;

import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

public class Questão13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Integer[] numeros = new Integer[3];

        for (int i = 0; i < 3; i++) {
            System.out.print("Digite o " + (i+1) + "B: numero: ");
            numeros[i] = sc.nextInt();
        }

        Arrays.sort(numeros, Collections.reverseOrder());

        System.out.println("Ordem decrescente: " + numeros[0] + ", " + numeros[1] + ", " + numeros[2]);

        sc.close();
    }
}







