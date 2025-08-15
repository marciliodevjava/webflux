package br.com.alura.codechella.service;

import br.com.alura.codechella.dto.EventoDto;
import br.com.alura.codechella.dto.EventoRequestDto;
import br.com.alura.codechella.dto.TraducaoDto;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface EventoService {
    Flux<EventoDto> obterTodos();

    Mono<EventoDto> obeterPorId(Long id);

    Mono<EventoDto> cadastro(EventoRequestDto dto);

    Mono<Void> remover(Long id);

    Mono<EventoDto> atualizar(Long id, EventoRequestDto dto);

    Flux<EventoDto> obterPorTipo(String tipo);

    Mono<String> obterTraducao(Long id, String idioma);
}
