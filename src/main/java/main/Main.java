
package main;

import controller.EventoController;
import controller.UsuarioController;
import view.ConsoleView;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ConsoleView view = new ConsoleView(scanner);
        UsuarioController usuarioController = new UsuarioController();
        EventoController eventoController = new EventoController(usuarioController);

        view.exibirMensagem("Bem-vindo ao Sistema de Eventos!");

        boolean executando = true;
        while (executando) {
            view.exibirMenuPrincipal();
            int opcao = view.lerOpcao();

            switch (opcao) {
                case 1 -> usuarioController.cadastrarUsuario(view);
                case 2 -> eventoController.cadastrarEvento(view);
                case 3 -> eventoController.listarEventos(view);
                case 4 -> eventoController.participarEvento(view);
                case 5 -> eventoController.cancelarParticipacao(view);
                case 6 -> eventoController.listarEventosConfirmados(view);
                case 7 -> eventoController.listarEventosOcorrendoAgora(view);
                case 8 -> eventoController.listarEventosPassados(view);
                case 9 -> {
                    eventoController.salvarEventos();
                    view.exibirMensagem("Encerrando o sistema. Até mais!");
                    executando = false;
                }
                default -> view.exibirMensagem("Opção inválida. Tente novamente.");
            }
        }

        scanner.close();
    }
}
