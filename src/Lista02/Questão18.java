package Lista02;

import java.util.Scanner;

public class Questão18 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int CODIGO;

        System.out.println("Digite um numero entre 1 e 3: ");
        CODIGO = input.nextInt();


        switch(CODIGO){
            case 1:
                System.out.print("Um");
                break;

            case 2:
                System.out.print("Dois");
                break;
            case 3:
                System.out.print("Tres");
                break;
            default:
                System.out.println("ERRO");
                break;
        }

    }
}
