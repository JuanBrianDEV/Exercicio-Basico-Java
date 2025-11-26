package Lista02;

import java.util.Scanner;

public class Questão17 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int numero;

        System.out.print("Digite o numero: ");
        numero = input.nextInt();

        if ( numero >= 0 && numero<=9){
            System.out.println("Valor válido");
        }

        else{
            System.out.println("Valor inválido");
        }
    }
}
