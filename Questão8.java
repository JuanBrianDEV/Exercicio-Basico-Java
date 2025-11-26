package Lista1;

import java.util.Scanner;

public class Questão8 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double volume, raio, altura;

        System.out.print("Digite o raio: ");
        raio = input.nextDouble();

        System.out.print("Digite o altura: ");
        altura = input.nextDouble();

        volume = 3.14159 * raio * raio * altura;

        System.out.print("O volume da lata de óleo é de: " + volume);

    }
}
