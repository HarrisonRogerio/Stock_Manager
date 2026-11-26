import java.util.Scanner;
import java.util.ArrayList;

/* Feito ARRAYLIST. não comitado ainda */
public class Main {

    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        int opcao;
        ArrayList<String> membros = new ArrayList<>(); 
        
        do {
            System.out.println("Escolha uma opção: ");
            System.out.println();
            System.out.println("1 - Cadastrar aventureiro");
            System.out.println("2 - Listar aventureiro");
            System.out.println("0 - Sair");

            opcao = read.nextInt();
            read.nextLine();
            

            switch (opcao) {
                case 0:
                    System.out.println("Obrigado, até a próxima \n programa Encerrado");
                    break;


                case 1:
                    String nome;

                    System.out.println("1 escolhida");
                    System.out.println("");
                    System.out.println("Digite seu nickname: ");
                    nome = read.nextLine();
                    membros.add(nome);

                    System.out.println("Bem sucedida, nome cadastrado: " + membros.get(membros.size() - 1));

                    



                    break;
                
                case 2:
                    System.out.println("2 escolhida");  

                    if (membros.isEmpty()) {
                        System.out.println("Nenhum aventureiro está cadastrado no momento.");
                        break;
                    }

                    System.out.println("Aventureiros Cadastrados: ");

                    for (String nomes : membros) {
                        System.out.println(nomes);
                    }

                    break;

                default:
                    System.out.println("Apenas números listados no menu");
                    break;
            }


        } while(opcao != 0);


        read.close();
    }
}
