import java.util.Scanner;
import java.util.ArrayList;
import java.util.InputMismatchException;


public class Main {

    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);                
        ArrayList<String> membros = new ArrayList<>(); 
        int opcao = -1;       
       
        do {
            System.out.println("Escolha uma opção: ");
            System.out.println();
            System.out.println("1 - Cadastrar aventureiro");
            System.out.println("2 - Listar aventureiro");
            System.out.println("0 - Sair");

            try {
                opcao = read.nextInt();            
                read.nextLine();                   
                
            } catch (InputMismatchException e) {
                read.nextLine();
                System.out.println("Apenas números!");
                continue;
            }         
            

            switch (opcao) {
                case 0:
                    System.out.println("Obrigado, até a próxima \n programa Encerrado");
                    break;

                case 1:                  

                    System.out.println("1 escolhida");
                    System.out.println("");
                    System.out.println("Digite seu nickname: ");                
                    
                    String nome = read.nextLine();

                    while (nome.isBlank()) {
                        System.out.println("é necessário um Nome!");
                        System.out.print("Nickname: ");
                        nome = read.nextLine();
                    }

                    membros.add(nome);

                    System.out.println("Bem sucedido, nome cadastrado: " + membros.get(membros.size() - 1));

                    break;
                
                case 2:
                    System.out.println("2 escolhida");  

                    if (membros.isEmpty()) {
                        System.out.println("Nenhum aventureiro está cadastrado no momento.");
                        break;
                    }

                    System.out.println("Aventureiros Cadastrados: " + membros.size());

                    for (int index = 0; index < membros.size(); index++) {
                        System.out.println(index + 1 +". " + membros.get(index)); //Conta a partir de 1.
                    }

                    System.out.println("");

                    break;

                default:
                    System.out.println("Apenas números listados no menu");
                    break;
            }


        } while(opcao != 0);


        read.close();
    }
}
