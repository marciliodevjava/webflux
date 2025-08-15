package br.com.alura.codechella.dto;

import reactor.core.publisher.Mono;

public record TraducaoDto(Mono<String> descricao) {
}
