package Lista1;

import java.util.Scanner;

public class questão5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);


        double velocidadeMedia,distancia, tempoGasto,litrosUsados;


        System.out.println("Digite o tempo gasto da viagem: ");
        tempoGasto = input.nextFloat();

        System.out.println("Digite a velocidade media da viagem: ");
        velocidadeMedia = input.nextFloat();

        distancia = tempoGasto*velocidadeMedia;
        litrosUsados =  distancia/12;

        System.out.println("Tempo gasto: "+tempoGasto);
        System.out.println("Velocidade media: "+velocidadeMedia);
        System.out.println("Distancia: "+distancia);
        System.out.printf("Litros usados: %.2f litros%n", litrosUsados);



    }
}
