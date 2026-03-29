public interface MyArrayListTAD {


    //Inserção
    void addFisrt(int Valor);
    void addLast(int valor);
    void  insertAt(int index,int valor);
    //Remoção
    void remove (int valor);
    void removeFirst();
    void removeLast();
    void removeAt(int index);
    //Busca
    void find (int valor);
    void get (int index);
    void set(int index, int valor);
    void addSorted( int valor);
    void isFull();
    boolean isEmply();


}