package Lista1;

import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

public class Questão7 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double fahrenheit, celsius;

        System.out.print("Digite o grau de temperatura em fahrenheit: ");
        fahrenheit = input.nextFloat();

        celsius = (fahrenheit - 32) * 5 / 9;

        System.out.print("A temperatura em celsius é: " + celsius);

    }
}
