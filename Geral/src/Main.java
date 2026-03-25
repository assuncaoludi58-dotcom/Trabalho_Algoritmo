

public class Main {
    public static void main(String[] args) {

        System.out.println("Elementos da fila");
        Fila f= new Fila(5);
        f.enqueue (10);
        f.enqueue (20);
        f.enqueue (30);
        f.enqueue (40);
        f.enqueue (50);
        System.out.println("Enfileirado");
        f.imprimir();

        f.dequeue ();
        System.out.println("Desenfileirada!");
        f.imprimir();

         
    }
}