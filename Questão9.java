package Lista1;

import java.util.Scanner;

public class Questão9 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int dias,meses,anos, idadeDias;

        System.out.print("Digite o dia: ");
        dias = input.nextInt();
        System.out.print("Digite o mes: ");
        meses = input.nextInt();
        System.out.print("Digite o ano: ");
        anos = input.nextInt();

        idadeDias = anos * 365 + meses * 30 + dias;

        System.out.println("A idade dela em dias é: " + idadeDias);
    }
}
