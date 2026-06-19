package model;

public class Livro {
    private Long id;
    private String titulo;
    private String autor;
    private boolean disponivel;

    public Livro(Long id, String titulo, String autor) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.disponivel = true;
    }
    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

//    public void setTitulo(String titulo) {
//        if (titulo == null || titulo.isBlank()) {
//            throw new IllegalArgumentException("Titulo iválido");
//        }
//        this.titulo = titulo;
//    }

    public String getAutor() {
        return autor;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void emprestar() {
        this.disponivel = false;
    }

    public void devolver() {
        this.disponivel = true;
    }

    @Override
    public String toString() {
        return "Livro{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", disponivel=" + disponivel +
                '}';
    }


}
