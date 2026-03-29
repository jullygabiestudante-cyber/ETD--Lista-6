import java.awt.*;
import java.util.Scanner;

public class MyList {


    public static void main(String[] args) {

        MyArrayList lista = new MyArrayList(10);
        int opcao,index,valor;
        Scanner sc = new Scanner(System.in);
        System.out.println ("Elementos Atuais :");

        lista.add(10);
        lista.add(20);
        lista.add(30);
        lista.add(50);
        lista.add(60);
        lista.add(70);

        lista.display1();


        Menu mu = new Menu();
        mu.menu();
        do {
            opcao = sc.nextInt();
            switch (opcao) {

                case 1: //addFisrt
                    System.out.println("Digite o valor para adicionar:");
                    valor = sc.nextInt();
                    lista.addFisrt(valor);

                    break;
                case 2: //addLast
                    System.out.println("Digite o valor para adicionar:");
                    valor = sc.nextInt();
                    lista.addLast(35);
                    break;
                case 3: //insertAt
                    System.out.println("Digite o valor para adicionar:");
                    valor = sc.nextInt();
                    index = sc.nextInt();
                    lista.insertAt(index,valor);

                    break;

                case 4: // removeFirst
                    lista.removeFirst();

                    break;
                case 5://removeLast
                    lista.removeLast();
                    break;

                case 6:
                    System.out.println("Qual indice deseja excluir um elemento:");
                    index = sc.nextInt();
                    lista.removeAt(index);
                    break;
                case 7: // remove
                    System.out.println("Qual elemento deseja Excluir:");
                    valor = sc.nextInt();
                    lista.remove(valor);
                    break;
                case 8: // find

                    System.out.println("Digite o valor que procura:");
                    valor = sc.nextInt();
                    lista.find(valor);

                    break;
                case 9:
                    System.out.println("Qual indice deseja realizar um get ");
                    index = sc.nextInt();
                    lista.get(index);
                    break;
                case 10:
                    valor = sc.nextInt();
                    index = sc.nextInt();

                    break;
                case 11:
                    System.out.println("Digite o valor para adicionar:");
                    valor = sc.nextInt();
                    lista.addSorted(valor);
                    break;
                case 0:
                    System.out.println("Saindo .....");
                    break;
            }


        } while (opcao != 0);


    }
}