public class Node {
    int dado; 
    Livro livro;
    Node next;

    public Node(int dado){
        this.dado = dado;
        this.next = null;
    }

    public Node(Livro livro){
        this.livro = livro;
        this.next = null;
    }
}
