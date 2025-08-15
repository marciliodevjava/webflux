package br.com.alura.codechella.service.impl;

import br.com.alura.codechella.dto.EventoDto;
import br.com.alura.codechella.dto.EventoRequestDto;
import br.com.alura.codechella.enuns.TipoEvento;
import br.com.alura.codechella.model.Evento;
import br.com.alura.codechella.repository.EventoRepository;
import br.com.alura.codechella.service.EventoService;
import br.com.alura.codechella.utils.TraducaoDeTextos;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class EventoServiceImpl implements EventoService {
    private final EventoRepository repository;

    public EventoServiceImpl(EventoRepository repository) {
        this.repository = repository;
    }

    @Override
    public Flux<EventoDto> obterTodos() {
        return this.repository.findAll()
                .map(EventoDto::toDto);
    }

    @Override
    public Mono<EventoDto> obeterPorId(Long id) {
        return this.repository.findById(id)
                .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND)))
                .map(EventoDto::toDto);
    }

    @Override
    public Mono<EventoDto> cadastro(EventoRequestDto dto) {
        return this.repository.save(new Evento(dto)).map(EventoDto::toDto);
    }

    @Override
    public Mono<Void> remover(Long id) {
        return this.repository.findById(id)
                .flatMap(this.repository::delete);
    }

    @Override
    public Mono<EventoDto> atualizar(Long id, EventoRequestDto dto) {
        return this.repository.findById(id)
                .switchIfEmpty(Mono.error(new ResponseStatusException(HttpStatus.NOT_FOUND)))
                .flatMap(e -> {
                    e.setTipo(dto.tipo());
                    e.setNome(dto.nome());
                    e.setData(dto.data());
                    e.setDescricao(dto.descricao());
                    return this.repository.save(e);
                })
                .map(EventoDto::toDto);
    }

    @Override
    public Flux<EventoDto> obterPorTipo(String tipo) {
        TipoEvento tipoEvento = TipoEvento.valueOf(tipo.toUpperCase());
        return this.repository.findByTipo(tipoEvento)
                .map(EventoDto::toDto);
    }

    @Override
    public Mono<String> obterTraducao(Long id, String idioma) {
        return this.repository.findById(id)
                .flatMap(e -> TraducaoDeTextos.obterTraducao(e.getDescricao(), idioma));
    }

}
