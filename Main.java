import java.util.Scanner;
import java.util.ArrayList;
import java.util.InputMismatchException;


public class Main {

    public static void main(String[] args) {
        Scanner read = new Scanner(System.in);                
        ArrayList<String> products = new ArrayList<>(); 
        int option = -1;       
       
        do {
            System.out.println("Escolha uma opção: ");
            System.out.println();
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Listar produtos");
            System.out.println("0 - Sair");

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
                        System.out.println(index + 1 +". " + products.get(index)); //Conta a partir de 1.
                    }

                    System.out.println("");

                    break;
                
                case 3: 
                    


                    break;
                default:
                    System.out.println("Apenas números listados no menu");
                    break;
            }


        } while(option != 0);


        read.close();
    }
}
