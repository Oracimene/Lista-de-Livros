public class List {
    Livro livro;
    Node head;
    Node tail;
    Node current;
    public List(){
        this.head = null;
        this.tail = null;
        this.current = null;
    }
    
    public void add(Livro livro){
        Node newNode = new Node(livro);
        if(this.head == null){
            this.head = newNode;
            this.tail = newNode;
        } else {
            this.tail.next = newNode;
            this.tail = newNode;
        }
    }

    public void removeHead(){
        if(this.head == null){
            System.out.println("Lista vazia, nada para remover.");
            return;
        }
        this.head = this.head.next;
        if(this.head == null){
            this.tail = null;
        }
    }

    public void removeTail(){
        if(this.head == null){
            System.out.println("Lista vazia, nada para remover.");
            return;
        }
        this.head = this.head.next;
        if(this.head == null){
            this.tail = null;
        }
    }
    
    public void search(String titulo){
        Node temp = this.head;
        while(temp != null){
            if(temp.livro.titulo.equals(titulo)){
                System.out.println("Livro encontrado: Título: " + temp.livro.titulo + ", Autor: " + temp.livro.autor + ", Ano de Publicação: " + temp.livro.anoPub);
                return;
            }
            temp = temp.next;
        }
        System.out.println("Livro não encontrado.");
    }



    public void imprimirLivroMaisAntigo() {
    if (this.head == null) {
        System.out.println("A lista está vazia.");
        return;
    }

    Node temp = this.head;
    Node maisAntigo = temp;

    while (temp != null) {
        if (temp.livro.anoPub.isBefore(maisAntigo.livro.anoPub)) {
            maisAntigo = temp;
        }
        temp = temp.next;
    }

    System.out.println("Livro mais antigo:");
    System.out.println("Título: " + maisAntigo.livro.titulo +
                       ", Autor: " + maisAntigo.livro.autor +
                       ", Ano de Publicação: " + maisAntigo.livro.anoPub);
}


    public void display(){
        Node temp = this.head;
        System.out.println("Lista da Biblioteca da casa do Ícaro: ");
        while(temp != null){
            
            System.out.println("Título: " + temp.livro.titulo + ", Autor: " + temp.livro.autor + ", Ano de Publicação: " + temp.livro.anoPub);
            System.out.println("-------------------------");
            temp = temp.next;
        }
    }

}
