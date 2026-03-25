public class Pilha {
    private int topo;
    private int[] dados;

   public Pilha(int tamanho){
        topo = -1;
        dados = new int[tamanho];
    }

    public boolean isFull() {
        return topo == dados.length-1;
    }

    public boolean isEmpty() {
       return topo == -1;
    }

    public void push(int valor) {
        if (isFull()) {
            System.out.println("Pilha cheia");
            return;
        }
        topo++;
        dados[topo] = valor;
    }

public int pop() {
        if (isEmpty()) {
            System.out.println("Pilha vazia");
            return -1;
        }
        int valor = dados[topo];
        topo--;
        return valor;
    }
    public int peek() {
       if (isEmpty()){
           System.out.println("Pilha vazia");
           return -1;
       }
        return dados[topo];
    }
    public void imprimir() {
       if (isEmpty()){
           System.out.println("Pilha vazia");
           return;
       }
       for (int i=topo; i>=0; i--){
           System.out.println(dados[i] + (i== topo? "<-topo" : ""));
       }

    }
}
