
package controller;

import model.Usuario;
import view.ConsoleView;

public class UsuarioController {
    private Usuario usuarioAtual;

    public void cadastrarUsuario(ConsoleView view) {
        view.exibirMensagem("\n--- Cadastro de Usuário ---");
        String nome = view.lerTexto("Nome: ");
        String email = view.lerTexto("Email: ");
        String cidade = view.lerTexto("Cidade: ");

        usuarioAtual = new Usuario(nome, email, cidade);
        view.exibirMensagem("Usuário cadastrado com sucesso!");
    }

    public Usuario getUsuarioAtual() {
        return usuarioAtual;
    }

    public boolean usuarioEstaCadastrado() {
        return usuarioAtual != null;
    }
}
