package br.com.alura.codechella.dto;

import br.com.alura.codechella.enuns.TipoEvento;
import br.com.alura.codechella.model.Evento;

import java.time.LocalDate;

public record EventoDto(Long id,
                        TipoEvento tipo,
                        String nome,
                        LocalDate data,
                        String descricao) {

    public static EventoDto toDto(Evento evento) {
        return new EventoDto(evento.getId(),
                evento.getTipo(),
                evento.getNome(),
                evento.getData(),
                evento.getDescricao());
    }
}
