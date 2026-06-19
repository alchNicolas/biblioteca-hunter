package main;

import model.Emprestimo;
import model.Livro;
import model.Usuario;
import service.EmprestimoService;
import service.LivroService;
import service.UsuarioService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LivroService livroService = new LivroService();
        UsuarioService usuarioService = new UsuarioService();
        EmprestimoService emprestimoService = new EmprestimoService();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        Scanner scanner = new Scanner(System.in);
        int opcao = 0;

        String menu = """
                ===== Biblioteca Hunter =====                   
                
                1 - Cadastrar livro
                2 - Emprestar livro
                3 - Devolver livro
                4 - Remover livro
                5 - Consultar livros disponíveis
                6 - Listar livros
                7 - Cadastrar usuário
                8 - Listar usuarios
                9 - Excluir usuario
                10 - Listar empréstimos
                11 - Listar empréstimos ativos
                12 - Encerrar
                
                Escolha uma opção:
                """;

        while (opcao != 12) {
            try {

                System.out.println(menu);
                opcao = Integer.parseInt(scanner.nextLine());

                switch (opcao) {
                    case 1:
                        System.out.println("Digite o título do livro:");
                        String titulo = scanner.nextLine();

                        System.out.println("Digite o nome do autor:");
                        String autor = scanner.nextLine();

                        livroService.cadastrarLivro(titulo, autor);

                        System.out.println("Livro cadastrado com sucesso!");
                        break;

                    case 2:
                        System.out.println("Livros cadastrados:");
                        livroService.listarLivros()
                                .forEach(System.out::println);

                        System.out.println("Usuários cadastrados:");
                        usuarioService.listarUsuarios()
                                .forEach(System.out::println);

                        System.out.println("Digite o ID do livro:");
                        Long idLivro = Long.parseLong(scanner.nextLine());

                        System.out.println("Digite o ID do usuário:");
                        Long idUsuario = Long.parseLong(scanner.nextLine());

                        Livro livro = livroService.buscaPorId(idLivro);
                        Usuario usuario = usuarioService.buscarPorId(idUsuario);

                        emprestimoService.emprestarLivro(livro, usuario);
                        System.out.println("Empréstimo realizado com sucesso!");
                        break;

                    case 3:
                        System.out.println("Empréstimos ativos:");
                        emprestimoService.listarEmprestimosAtivos()
                                .forEach(System.out::println);
                        System.out.println("Digite o ID do emprestimo:");
                        Long idEmprestimo = Long.parseLong(scanner.nextLine());

                        Emprestimo emprestimo = emprestimoService.buscarPorId(idEmprestimo);
                        emprestimoService.devolverLivro(emprestimo);
                        System.out.println("Livro devolvido com sucesso!");
                        break;

                    case 4:
                        System.out.println("Livros cadastrados:");
                        livroService.listarLivros()
                                        .forEach(System.out::println);
                        System.out.println("Digite o ID do livro:");
                        Long idRemove = Long.parseLong(scanner.nextLine());

                        livroService.removerLivro(idRemove);
                        System.out.println("Livro removido com sucesso!");
                        break;

                    case 5:
                        System.out.println("Livros disponíveis:");
                        livroService.listarDisponiveis()
                                .forEach(System.out::println);
                        break;

                    case 6:
                        System.out.println("Nossos livros:>");
                        livroService.listarLivros()
                                .forEach(System.out::println);
                        break;

                    case 7:
                        System.out.println("Digite o nome:");
                        String nome = scanner.nextLine();

                        System.out.println("Digite o sobrenome:");
                        String sobrenome = scanner.nextLine();

                        System.out.println("Informe a data de nascimento (dd/MM/yyyy):");
                        LocalDate dataNascimento = LocalDate.parse(
                                scanner.nextLine(),
                                formatter);

                        System.out.println("Insira o email:");
                        String email = scanner.nextLine();

                        System.out.println("Insira o telefone:");
                        String telefone = scanner.nextLine();

                        usuarioService.cadastrarUsuario(nome, sobrenome, dataNascimento, email, telefone);
                        System.out.println("Usuario cadastrado com sucesso!");
                        break;

                    case 8:
                        usuarioService.listarUsuarios()
                                .forEach(System.out::println);
                        break;

                    case 9:
                        System.out.println("Usuários cadastrados:");
                        usuarioService.listarUsuarios()
                                .forEach(System.out::println);
                        System.out.println("digite o ID do usuário:");
                        Long idExcluir = Long.parseLong(scanner.nextLine());

                        usuarioService.excluirUsuario(idExcluir);
                        System.out.println("Usuário excluido com sucesso!");
                        break;

                    case 10:
                        System.out.println("Empréstimos cadastrados:");
                        emprestimoService.listarEmprestimos()
                                .forEach(System.out::println);
                        break;

                    case 11:
                        System.out.println("Empréstimos ativos:");
                        emprestimoService.listarEmprestimosAtivos()
                                .forEach(System.out::println);
                        break;

                    case 12:
                        System.out.println("Encerrando...");
                        break;
                    default:
                        System.out.println("Opção inválida, tente novamente!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Digite apenas números");
            } catch (RuntimeException e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
        scanner.close();
    }
}
