package Lista1;

import java.util.Scanner;

public class Questão6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double celsius, fahrenheit;

        System.out.print("Digite o grau de temperatura em celsius: ");
        celsius = input.nextFloat();

        fahrenheit = (9 * celsius + 160) / 5;

        System.out.println("A temperatura em fahrenheit é: " + fahrenheit);

    }
}
