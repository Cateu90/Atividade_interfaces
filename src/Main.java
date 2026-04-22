import java.util.Scanner;

public class Main {
    static void main() {
        int valorproduto = 18;


        Scanner entradadedados = new Scanner(System.in);
        int opcao = 0;
        while (opcao != 5) {
            System.out.println("\n----OPCAO DE PAGAMENTO----");
            System.out.println(" 1. Dinheiro");
            System.out.println(" 2. Credito");
            System.out.println(" 3. Debito");
            System.out.println(" 4. Pix");
            System.out.println(" 5. Sair");
            System.out.print("Digite a opcao desejada: ");

            opcao = entradadedados.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("Voce pagou o valor de : " + valorproduto);
                    pagamento meio = new dinheiro();
                    meio.realizarpagamento();
                    break;

                case 2:
                    System.out.println("Voce pagou o valor de : " + valorproduto);
                    pagamento meio1 = new credito();
                    meio1.realizarpagamento();
                    break;

                case 3:
                    System.out.println("Voce pagou o valor de : " + valorproduto);
                    pagamento meio2 = new debito();
                    meio2.realizarpagamento();
                    break;

                case 4:
                    System.out.println("Voce pagou o valor de : " + valorproduto);
                    pagamento meio3 = new pix();
                    meio3.realizarpagamento();
                    break;

                case 5:
                    break;

                default:
                    System.out.println("Voce digitou uma opcao invalida");


            }


        }




    }
}