
package data;

import model.Evento;

import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class EventoRepository {
    private static final String FILE_NAME = "events.data";

    public List<Evento> carregarEventos() {
        List<Evento> eventos = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                String[] partes = linha.split(";");
                if (partes.length == 6) {
                    String nome = partes[0];
                    String endereco = partes[1];
                    String categoria = partes[2];
                    LocalDateTime horario = LocalDateTime.parse(partes[3]);
                    String descricao = partes[4];
                    boolean confirmado = Boolean.parseBoolean(partes[5]);

                    Evento evento = new Evento(nome, endereco, categoria, horario, descricao);
                    if (confirmado) {
                        evento.confirmarPresenca();
                    }
                    eventos.add(evento);
                }
            }
        } catch (IOException e) {
            System.out.println("Arquivo de eventos não encontrado. Será criado ao salvar.");
        }

        return eventos;
    }

    public void salvarEventos(List<Evento> eventos) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Evento evento : eventos) {
                writer.write(String.join(";",
                    evento.getNome(),
                    evento.getEndereco(),
                    evento.getCategoria(),
                    evento.getHorario().toString(),
                    evento.getDescricao(),
                    String.valueOf(evento.isConfirmado())
                ));
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar eventos: " + e.getMessage());
        }
    }
}
