
package model;

import java.time.LocalDateTime;

public class Evento {
    private String nome;
    private String endereco;
    private String categoria;
    private LocalDateTime horario;
    private String descricao;
    private boolean confirmado;

    public Evento(String nome, String endereco, String categoria, LocalDateTime horario, String descricao) {
        this.nome = nome;
        this.endereco = endereco;
        this.categoria = categoria;
        this.horario = horario;
        this.descricao = descricao;
        this.confirmado = false;
    }

    public String getNome() {
        return nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public String getCategoria() {
        return categoria;
    }

    public LocalDateTime getHorario() {
        return horario;
    }

    public String getDescricao() {
        return descricao;
    }

    public boolean isConfirmado() {
        return confirmado;
    }

    public void confirmarPresenca() {
        this.confirmado = true;
    }

    public void cancelarPresenca() {
        this.confirmado = false;
    }

    public boolean jaOcorreu() {
        return horario.isBefore(LocalDateTime.now());
    }

    public boolean estaOcorrendoAgora() {
        LocalDateTime agora = LocalDateTime.now();
        return horario.isBefore(agora.plusHours(1)) && horario.isAfter(agora.minusHours(1));
    }

    @Override
    public String toString() {
        return String.format(
            "Evento: %s\nEndereço: %s\nCategoria: %s\nHorário: %s\nDescrição: %s\nConfirmado: %s\n",
            nome, endereco, categoria, horario.toString(), descricao, confirmado ? "Sim" : "Não"
        );
    }
}
