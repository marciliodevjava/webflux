package br.com.alura.codechella.controller;

import br.com.alura.codechella.dto.EventoDto;
import br.com.alura.codechella.dto.EventoRequestDto;
import br.com.alura.codechella.dto.TraducaoDto;
import br.com.alura.codechella.service.EventoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Sinks;

import java.time.Duration;

@RestController
@RequestMapping("/eventos")
public class EventoController {
    private final EventoService eventoService;
    private final Sinks.Many<EventoDto> sink;

    public EventoController(EventoService eventoService) {
        this.eventoService = eventoService;
        this.sink = Sinks.many().multicast().onBackpressureBuffer();
    }

    @GetMapping//(produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<EventoDto> obterTodos() {
        return this.eventoService.obterTodos();
    }

    @GetMapping("/{id}")
    public Mono<EventoDto> obterPorId(@PathVariable Long id) {
        return this.eventoService.obeterPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<EventoDto> cadastro(@RequestBody EventoRequestDto dto) {
        return this.eventoService.cadastro(dto)
                .doOnSuccess(this.sink::tryEmitNext);
    }

    @DeleteMapping("{id}")
    public Mono<Void> remover(@PathVariable Long id) {
        return this.eventoService.remover(id);
    }

    @PatchMapping("{id}")
    public Mono<EventoDto> atualizar(@PathVariable Long id, @RequestBody EventoRequestDto dto) {
        return this.eventoService.atualizar(id, dto);
    }

    @GetMapping(value = "/categoria/{tipo}", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<EventoDto> obterPorTipo(@PathVariable String tipo) {
        return Flux.merge(this.eventoService.obterPorTipo(tipo), sink.asFlux())
                .delayElements(Duration.ofSeconds(1));
    }

    @GetMapping("/{id}/traduzir/{idioma}")
    public Mono<String> obtertraducao(@PathVariable Long id, @PathVariable String idioma) {
        return this.eventoService.obterTraducao(id, idioma);
    }
}
