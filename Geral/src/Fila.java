public class Fila {
    //Attributos
    private int iniciodaFila;
    private int fimdaFila;
    private int[] dadosFila;
    private int tamanho;
    private int quantidade;
    //Construtor
    public Fila(int tamanho){
        dadosFila = new int[tamanho];
        this.tamanho = tamanho;
        iniciodaFila = 0;
        fimdaFila = 0;
        quantidade = 0;

    }

    public boolean isFull(){
        boolean retorno = false;
       return quantidade == tamanho;

    }
    public boolean isEmpty(){
        return quantidade == 0;
    }
    public void enqueue(int valor){
        if (isFull()){
            System.out.println("Fila cheia");
            return;
        }
        dadosFila[fimdaFila] = valor;
        fimdaFila=(fimdaFila+1)%tamanho;
        quantidade++;
        System.out.println("Enqueue" + valor);
    }
    public int dequeue(){
        if (isEmpty()){
            System.out.println("Fila vazia");
            return -1;
        }
        int valor = dadosFila[iniciodaFila];
        dadosFila[iniciodaFila] = 0;
        iniciodaFila=(iniciodaFila+1)%tamanho;
        quantidade--;
        System.out.println("Dequeue");
        return valor;
    }
    public int peek(){
        if (isEmpty()){
            System.out.println("Fila vazia");
        }
        return dadosFila[iniciodaFila];
    }

    public int size(){
        return quantidade;
    }

    public void imprimir() {
        if (isEmpty()){
            System.out.println ("Fila vazia");
            return;
        }
        for (int i=0; i < quantidade; i++){
            int ver=(iniciodaFila + i) % tamanho;
            String pos= "";
            if (i == 0)pos= " <- inicio da Fila";
            if(i == quantidade-1) pos= " <- fim da Fila";
            System.out.println("|" + dadosFila[ver] + pos);
        }
    }

}
