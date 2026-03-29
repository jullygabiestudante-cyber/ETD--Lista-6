import java.util.Scanner;

public class MyArrayList implements MyArrayListTAD {

    private int[] array;
    private int capacidade;
    private int size;


    public MyArrayList(int capacidade) {
        this.capacidade = capacidade;
        this.array = new int[capacidade];
        this.size = 0;

    }

    public void add(int valor) {
        if (size < capacidade) {
            array[size] = valor;
            size++;
        } else {
            size = capacidade;
            isFull();
        }

    }

    @Override
    public void addFisrt(int Valor) {
        int i = 0;
        if (size < capacidade) {
            for (i = size; i > 0; i--) {
                array[i] = array[i - 1];
            }
            array[0] = Valor;
            size++;

            display();
        } else {
            isFull();
        }
    }

    @Override
    public void addLast(int valor) {
        int i;
        if (size < capacidade) {
            array[size] = valor;
            size++;
            display();
        } else {

            isFull();
        }


    }

    @Override
    public void insertAt(int index, int valor) {
        int i = 0;

        if (index < 0 || index > size) {
            System.out.println("Índice inválido!");
            return;
        }
        if (size < capacidade) {
            for (i = size; i > index; i--) {
                array[i] = array[i - 1];
            }
            array[index] = valor;
            size++;
            for (i = 0; i < size; i++) System.out.println(array[i]);

        } else {
            isFull();
        }
    }

    @Override
    public void removeFirst() {
        int i;
        if (size != 0) {

            for (i = 0; i < size - 1; i++) {

                array[i] = array[i + 1];
            }

            size--;
        }
    }

    @Override

    public void remove( int valor ){
        int index = 0;
        boolean achou;
       do {
            achou = false;
           for (int i = 0; i < size; i++) {
               if (array[i] == valor) {
                   index= i;
                   for (int j = index; j < size - 1; j++) {
                       array[i] = array[i + 1];
                   }

                       size--;
                       achou = true;
                       break;

               }
           }
       }while(achou);

            display();
    }



    @Override
    public void removeLast() {
        if (size > 0) {
            size--;
            display();
        } else {
            System.out.println("Lista vazia!");
        }
    }


    @Override
    public void removeAt(int index) {
        int i;
        if (index < 0 || index > size) {
            System.out.println("Índice inválido!");
            return;
        }
        if (size != 0) {

            for (i = index; i < size - 1; i++) {

                array[i] = array[i + 1];
            }

            size--;
        }
        display();
    }


    @Override
    public void find(int valor) {
        for (int i = 0; i < size; i++) {
            if (array[i] == valor) {
                System.out.println("Encontrado na posição: " + i);
                return;
            }
        }

        System.out.println("Valor não encontrado.");
    }

    @Override
    public void get(int index) {
        if (index >= 0 && index < size) {
            System.out.println("Valor no índice " + index + ": " + array[index]);
        } else {
            System.out.println("Índice inválido!");
        }
    }


    @Override
    public void set(int index, int valor) {

        if (index >= 0 && index < size) {
            array[index] = valor;
            display();
        } else {
            System.out.println("Erro: O índice " + index + " não existe na lista atual.");
        }
    }

        public void addSorted ( int valor){
            //Ordena a Lista;
            int i, j, aux, index = size;

            for (i = 0; i < size - 1; i++) {
                for (j = i + 1; j < size; j++) {

                    if (array[i] > array[j]) {
                        aux = array[i];
                        array[i] = array[j];
                        array[j] = aux;

                    }
                }


            }
            // Busca a posicao onde inserir
            for (i = 0; i < size; i++) {

                if (array[i] > valor) {
                    index = i;
                    break;
                }

            }
            // insere a posicao se tiver espaço
            if (size < capacidade) {

                for (i = size; i > index; i--) {
                    array[i] = array[i - 1];

                }

                array[index] = valor;
                size++;
            }

            display();


        }


        public void display() {
            int i;
            for (i = 0; i < size; i++) System.out.println(array[i]);

        }
        public void display1() {
        int i;
        for (i = 0; i < size; i++) System.out.print("[" +array[i] + "];");

    }

        public boolean isEmply() {
            return size == 0;
        }

        public void isFull(){
            if( size >= capacidade)
                System.out.println("Lista cheia");
        }


    }