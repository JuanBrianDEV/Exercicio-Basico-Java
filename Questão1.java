package Lista1;

import java.util.Scanner;

public class Questão1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int estoqueMedio, estoqueMinimo , estoqueMaximo;

        System.out.println("Digite a quantidade mínima de peças: ");
        estoqueMinimo = input.nextInt();
        System.out.println("Digite a quantidade máxima de peças: ");
        estoqueMaximo = input.nextInt();

        estoqueMedio = (estoqueMinimo + estoqueMaximo) / 2 ;

        System.out.println("O estoque médio de peças é de: " + estoqueMedio);


    }

}
