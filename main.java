import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);

        int opcao;
        
        do {
            System.out.println("Escolha uma opção: ");
            System.out.println();
            System.out.println("1 - Cadastrar aventureiro");
            System.out.println("2 - Listar aventureiro");
            System.out.println("0 - Sair");

            opcao = read.nextInt();

            switch (opcao) {
                case 0:
                    System.out.println("Obrigado, até a próxima");
                    break;


                case 1:
                    System.out.println("1 escolhida");

                    break;
                
                case 2:
                    System.out.println("2 escolhida");
                    break;

                default:
                    System.out.println("Apenas números listados no menu");
                    break;
            }


        } while(opcao != 0);


        read.close();
    }
}
