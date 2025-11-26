package Lista1;

import java.util.Scanner;

public class Questão4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int A,B,C,D;


        System.out.println("Digite um valor para A: ");
        A = input.nextInt();
        System.out.println("Digite um valor para B: ");
        B = input.nextInt();
        System.out.println("Digite um valor para C: ");
        C = input.nextInt();
        System.out.println("Digite um valor para D: ");
        D = input.nextInt();

        int adiçãoAB = A+B, adiçãoAC = A+C, adiçãoAD = A+D, adiçãoBC = B+C, adiçãoBD = B+D, adiçãoCD = C + D;
        int multAB = A*B, multiAC = A*C, multiAD = A*D, multiBC = B*C, multiBD = B*D, multiCD = C * D;

        System.out.println("Distributivas soma:\n" + "A+B: " + adiçãoAB + "\nA+C: " +adiçãoAC+ "\nA+D: " +adiçãoAD+ "\nB+C: " +adiçãoBC+ "\nB+D: " +adiçãoBD+ "\nC+D: " +adiçãoCD+
                "\nMultiplicação: " + "\nAxB: " + multAB + "\nAxC: " +multiAC + "\nAxD: " + multiAD + "\nBxC: " +multiBC + "\nBxD: " +multiBD+ "\nCxD: " +multiCD);



    }
}
