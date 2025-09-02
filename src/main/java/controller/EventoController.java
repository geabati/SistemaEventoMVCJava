
package controller;

import model.Evento;
import model.Usuario;
import view.ConsoleView;
import data.EventoRepository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class EventoController {
    private List<Evento> eventos;
    private UsuarioController usuarioController;
    private EventoRepository repository;

    public EventoController(UsuarioController usuarioController) {
        this.usuarioController = usuarioController;
        this.repository = new EventoRepository();
        this.eventos = repository.carregarEventos();
    }

    public void cadastrarEvento(ConsoleView view) {
        if (!usuarioController.usuarioEstaCadastrado()) {
            view.exibirMensagem("Você precisa cadastrar um usuário antes de criar eventos.");
            return;
        }

        view.exibirMensagem("\n--- Cadastro de Evento ---");
        String nome = view.lerTexto("Nome do evento: ");
        String endereco = view.lerTexto("Endereço: ");
        String categoria = view.lerTexto("Categoria (Festa, Esporte, Show, etc.): ");
        String descricao = view.lerTexto("Descrição: ");
        String dataHoraStr = view.lerTexto("Data e hora (formato: yyyy-MM-ddTHH:mm): ");

        try {
            LocalDateTime horario = LocalDateTime.parse(dataHoraStr);
            Evento evento = new Evento(nome, endereco, categoria, horario, descricao);
            eventos.add(evento);
            view.exibirMensagem("Evento cadastrado com sucesso!");
        } catch (Exception e) {
            view.exibirMensagem("Formato de data/hora inválido.");
        }
    }

    public void listarEventos(ConsoleView view) {
        view.exibirMensagem("\n--- Lista de Eventos ---");
        if (eventos.isEmpty()) {
            view.exibirMensagem("Nenhum evento cadastrado.");
        } else {
            for (int i = 0; i < eventos.size(); i++) {
                view.exibirMensagem((i + 1) + ".\n" + eventos.get(i).toString());
            }
        }
    }

    public void participarEvento(ConsoleView view) {
        listarEventos(view);
        int escolha = Integer.parseInt(view.lerTexto("Digite o número do evento para confirmar presença: "));
        if (escolha > 0 && escolha <= eventos.size()) {
            eventos.get(escolha - 1).confirmarPresenca();
            view.exibirMensagem("Presença confirmada!");
        } else {
            view.exibirMensagem("Evento inválido.");
        }
    }

    public void cancelarParticipacao(ConsoleView view) {
        listarEventosConfirmados(view);
        int escolha = Integer.parseInt(view.lerTexto("Digite o número do evento para cancelar presença: "));
        List<Evento> confirmados = getEventosConfirmados();
        if (escolha > 0 && escolha <= confirmados.size()) {
            confirmados.get(escolha - 1).cancelarPresenca();
            view.exibirMensagem("Presença cancelada.");
        } else {
            view.exibirMensagem("Evento inválido.");
        }
    }

    public void listarEventosConfirmados(ConsoleView view) {
        view.exibirMensagem("\n--- Eventos Confirmados ---");
        List<Evento> confirmados = getEventosConfirmados();
        if (confirmados.isEmpty()) {
            view.exibirMensagem("Nenhum evento com presença confirmada.");
        } else {
            for (int i = 0; i < confirmados.size(); i++) {
                view.exibirMensagem((i + 1) + ".\n" + confirmados.get(i).toString());
            }
        }
    }

    public void listarEventosOcorrendoAgora(ConsoleView view) {
        view.exibirMensagem("\n--- Eventos Ocorrendo Agora ---");
        for (Evento evento : eventos) {
            if (evento.estaOcorrendoAgora()) {
                view.exibirMensagem(evento.toString());
            }
        }
    }

    public void listarEventosPassados(ConsoleView view) {
        view.exibirMensagem("\n--- Eventos Já Ocorridos ---");
        for (Evento evento : eventos) {
            if (evento.jaOcorreu()) {
                view.exibirMensagem(evento.toString());
            }
        }
    }

    public void salvarEventos() {
        repository.salvarEventos(eventos);
    }

    private List<Evento> getEventosConfirmados() {
        List<Evento> confirmados = new ArrayList<>();
        for (Evento evento : eventos) {
            if (evento.isConfirmado()) {
                confirmados.add(evento);
            }
        }
        return confirmados;
    }
}
