package br.com.alura.codechella.dto;

import br.com.alura.codechella.enuns.TipoEvento;

import java.time.LocalDate;

public record EventoRequestDto (
        TipoEvento tipo,
        String nome,
        LocalDate data,
        String descricao
    ){
}
