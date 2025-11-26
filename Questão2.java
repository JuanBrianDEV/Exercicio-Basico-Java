package Lista1;

import java.util.Scanner;

public class Questão2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        float cotaçãoDolar, valorDolar, valorReal;

        System.out.println("Digite o valor da cotação do Dolar: ");
        cotaçãoDolar = input.nextFloat();

        System.out.println("Digite o valor do Dólar: ");
        valorDolar = input.nextFloat();

        valorReal = valorDolar * cotaçãoDolar;

        System.out.println("O valor em reais é de: R$ "+valorReal);

    }

}
