public class App {
    public static void main(String[] args) throws Exception {
        Livro l1 = new Livro("O Senhor dos Anéis", "J.R.R. Tolkien", java.time.LocalDate.of(1954, 7, 29));
        Livro l2 = new Livro("1984", "George Orwell", java.time.LocalDate.of(1949, 6, 8));
        Livro l3 = new Livro("A Revolução dos Bichos", "George Orwell;", java.time.LocalDate.of(1945, 8, 17));
        Livro l4 = new Livro("Fahrenheit 451", "Ray Bradbury", java.time.LocalDate.of(1953, 10, 19));
        Livro l5 = new Livro("Remover este livro", "Autor Desconhecido", java.time.LocalDate.of(2000, 1, 1));
        List livrolista = new List();
        livrolista.add(l1);
        livrolista.add(l2);
        livrolista.add(l3);
        livrolista.add(l4);
        livrolista.add(l5);
        livrolista.display();
        livrolista.imprimirLivroMaisAntigo();
        livrolista.removeHead();
        livrolista.removeTail();
        livrolista.display();
        livrolista.search("Revolução dos Bichos");
        livrolista.imprimirLivroMaisAntigo();

    }
}
