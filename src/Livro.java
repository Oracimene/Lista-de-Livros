import java.time.LocalDate;


public class Livro {
    String titulo;
    String autor;
    LocalDate anoPub;
    public Livro(String titulo, String autor, LocalDate anoPub){
        this.titulo = titulo;
        this.autor = autor;
        this.anoPub = anoPub;
    }

}
