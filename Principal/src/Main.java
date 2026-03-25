
public class Main {
    public static void main(String[] args) {
    Pilha G=new Pilha(4);
    G.push (10);
    G.push (20);
    G.push (30);
    G.push (40);
    System.out.println("Empilhada: ");
    G.imprimir();

    G.pop();
    System.out.println("Desempilhado: ");
    G.imprimir();


    }
}