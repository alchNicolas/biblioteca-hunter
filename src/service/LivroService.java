package service;

import model.Livro;

import java.util.ArrayList;
import java.util.List;

public class LivroService {

    private List<Livro> livros = new ArrayList<>();
    private Long proximoId = 1L;

    public void cadastrarLivro(
                    String titulo,
                    String autor
    ){
        Livro livro = new Livro(
                proximoId++,
                titulo,
                autor
                );
        livros.add(livro);
        }

        public List<Livro>  listarLivros(){
        return new ArrayList<>(livros);
        }

        public List<Livro> listarDisponiveis() {
        return livros.stream()
                .filter(Livro::isDisponivel)
                .toList();
        }

        public Livro buscaPorId(Long id) {
        return livros.stream()
                .filter(l -> l.getId().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new RuntimeException("Livro não encontrado."));
        }

        public void removerLivro(Long id) {
        livros.remove(buscaPorId(id));
        }
    }

