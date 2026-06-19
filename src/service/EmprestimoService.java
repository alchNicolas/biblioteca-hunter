package service;

import model.Emprestimo;
import model.Livro;
import model.Usuario;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EmprestimoService {

    private List<Emprestimo> emprestimos = new ArrayList<>();
    private Long proximoId = 1L;

    public void emprestarLivro(Livro livro, Usuario usuario) {
        if (!livro.isDisponivel()) {
        throw new RuntimeException("O livro não está disponível");
        }

        Emprestimo emprestimo = new Emprestimo(
                proximoId++,
                livro,
                usuario,
                LocalDate.now(),
                LocalDate.now().plusDays(7)
        );

        emprestimos.add(emprestimo);

        livro.emprestar();
    }

    public void devolverLivro(Emprestimo emprestimo) {
        emprestimo.devolver();

        emprestimo.getLivro().devolver();
    }

    public List<Emprestimo> listarEmprestimos() {
        return new ArrayList<>(emprestimos);
    }

    public List<Emprestimo> listarEmprestimosAtivos() {
        return emprestimos.stream()
                .filter(Emprestimo::estaAtivo).toList();
    }

    public Emprestimo buscarPorId(Long id) {
       return emprestimos.stream()
                .filter(e -> e.getId().equals(id))
                .findFirst()
                .orElseThrow(() ->
        new RuntimeException("Emprestimo não encontrado."));
    }
}
