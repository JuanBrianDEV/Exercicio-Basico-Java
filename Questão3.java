package Lista1;

import java.util.Scanner;

public class Questão3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String NomeVendendor;
        int idFuncionario, codPeça, quantVendida;
        float preçoUnitario, comissao, totalVenda;

        System.out.println("Digite seu nome: ");
        NomeVendendor = input.nextLine();

        System.out.println("Digite sua identificação: ");
        idFuncionario = input.nextInt();

        System.out.println("Digite sua quantidade de vendas: ");
        quantVendida = input.nextInt();

        System.out.println("Digite o preço unitário das peças vendidas: ");
        preçoUnitario = input.nextFloat();

        totalVenda = preçoUnitario * quantVendida;
        comissao = totalVenda * 0.05f;

        System.out.println("O vendendor " + NomeVendendor + " fez um total de vendas: " + totalVenda + " e sua comissão é: " + comissao);


    }
}
