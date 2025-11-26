package Lista02;

import java.util.Scanner;

public class Questão16 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int num1,num2;

        System.out.print("Digite o primeiro número: ");
        num1 = input.nextInt();

        System.out.print("Digite o segundo número: ");
        num2 = input.nextInt();

        if(num1>num2){
            System.out.println("O número maior é: "+num1);
            System.out.println("o número menor é: "+num2);
        }

        else if(num1<num2){
            System.out.println("O número maior é: "+num2);
            System.out.println("O número menor é: "+num1);
        }

        else{
            System.out.println("Os números são iguais");
        }





    }
}
