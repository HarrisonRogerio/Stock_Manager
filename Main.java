import java.util.Scanner;
import java.util.ArrayList;
import java.util.InputMismatchException;

public class Main {

    private static void showMenu() {
        System.out.println("Escolha uma opção: ");
        System.out.println();
        System.out.println("1 - Cadastrar produto");
        System.out.println("2 - Listar produtos");
        System.out.println("3 - Remover produto");
        System.out.println("0 - Sair");
    }

    private static int readOption(Scanner read) {        

            while (true) {
                try {
                    int number = read.nextInt();
                    read.nextLine();

                    return number;
                } catch (InputMismatchException e) {
                    System.out.println("Apenas números!");
                    read.nextLine();
                                
                }
            }
        }

    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);
        ArrayList<String> products = new ArrayList<>();
        int option = -1;

        do {

            showMenu();

            option = readOption(read);

            System.out.println("BOA");

            try {
                option = read.nextInt();
                read.nextLine();

            } catch (InputMismatchException e) {
                read.nextLine();
                System.out.println("Apenas números!");
                continue;
            }

            switch (option) {
                case 0:
                    System.out.println("Obrigado, até a próxima \n programa Encerrado");
                    break;

                case 1:

                    System.out.println("");
                    System.out.println("Digite o nome do produto: ");

                    String productName = read.nextLine();

                    while (productName.isBlank()) {
                        System.out.println("é necessário um nome para o produto!");
                        System.out.print("produto: ");
                        productName = read.nextLine();
                    }

                    products.add(productName);

                    System.out.println("Bem sucedido, produto cadastrado: " + productName);

                    break;

                case 2:

                    if (products.isEmpty()) {
                        System.out.println("Nenhum produto está cadastrado no momento.");
                        break;
                    }

                    System.out.println("Produtos cadastrados: " + products.size());

                    for (int index = 0; index < products.size(); index++) {
                        System.out.println(index + 1 + ". " + products.get(index)); // Conta a partir de 1.
                    }

                    System.out.println("");

                    break;

                case 3:
                    boolean emptyArray = products.isEmpty();

                    if (emptyArray == true) {
                        System.out.println("Não há nenhum produto cadastrado para remoção.");
                        continue;
                    }

                    String confirmation = "A";
                    int indexRemove = 0;

                    do {

                        System.out.println("Pelo número do índice, remova os produtos desejados: ");

                        for (int index = 0; index < products.size(); index++) {

                            System.out.println(index + 1 + ": " + products.get(index));
                        }

                        System.out.println();

                        while (true) {

                            try {
                                indexRemove = read.nextInt();
                                read.nextLine();

                                break;
                            } catch (InputMismatchException e) {
                                read.nextLine();
                                System.out.println("Apenas números!");
                            }

                        }

                        if (indexRemove < 1 || indexRemove > products.size()) {
                            System.out.println("Erro, indice fora do limite de quantidade de produtos.");
                        } else {
                            products.remove(indexRemove - 1);

                            System.out.println("Produto Removido com sucesso");

                            for (int index = 0; index < products.size(); index++) {
                                System.out.println(index + 1 + ": " + products.get(index));
                            }
                        }

                        emptyArray = products.isEmpty();

                        if (emptyArray == true) {

                            System.out.println("Todos os itens foram removidos.");
                            break;
                        } else {
                            System.out.print("\n Deseja continuar a remover (S/N): ");
                            confirmation = read.nextLine().toUpperCase().trim();
                        }

                    } while (confirmation.equals("S"));

                    break;
                default:
                    System.out.println("Apenas números listados no menu");
                    break;
            }

        } while (option != 0);

        read.close();
    }
}
