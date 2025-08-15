package br.com.alura.codechella.repository;

import br.com.alura.codechella.enuns.TipoEvento;
import br.com.alura.codechella.model.Evento;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface EventoRepository extends ReactiveCrudRepository<Evento, Long> {
    Flux<Evento> findByTipo(TipoEvento tipo);
}
