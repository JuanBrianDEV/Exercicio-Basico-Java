package Lista02;

        import java.util.Scanner;

        public class Questão20 {
            public static void main(String[] args) {
                Scanner input = new Scanner(System.in);

                int a, b, c;

                a = lerPositivo(input, "Digite o valor de a: ");
                b = lerPositivo(input, "Digite o valor de b: ");
                c = lerPositivo(input, "Digite o valor de c: ");

                // Descobrir maior e menor
                int maior = Math.max(a, Math.max(b, c));
                int menor = Math.min(a, Math.min(b, c));

                // Calcular
                int multiplicacao = menor * maior;
                double divisao = (double) maior / menor;

                // Exibir
                System.out.println("Menor valor * Maior valor = " + multiplicacao);
                System.out.println("Maior valor / Menor valor = " + divisao);

                input.close();
            }

            public static int lerPositivo(Scanner input, String mensagem) {
                int valor;
                do {
                    System.out.print(mensagem);
                    valor = input.nextInt();
                    if (valor <= 0) {
                        System.out.println("Valor inválido! Digite um número maior que zero.");
                    }
                } while (valor <= 0);
                return valor;
            }
        }


