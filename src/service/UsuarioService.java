package service;

import model.Emprestimo;
import model.Usuario;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class UsuarioService {

    private List<Usuario> usuarios = new ArrayList<>();
    private Long proximoId = 1L;

    public void cadastrarUsuario(
            String nome,
            String sobrenome,
            LocalDate dataNascimento,
            String email,
            String telefone

    ) {

        Usuario usuario = new Usuario(
                proximoId++,
                nome,
                sobrenome,
                dataNascimento,
                email,
                telefone);
        usuarios.add(usuario);
        }

        public List<Usuario> listarUsuarios() {
        return new ArrayList<>(usuarios);
        }

    public Usuario buscarPorId(Long id) {
        return usuarios.stream()
                .filter(u -> u.getId().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new RuntimeException("Usuário não encontrado."));
    }

        public void excluirUsuario(Long id){
        usuarios.remove(buscarPorId(id));
        }
    }
