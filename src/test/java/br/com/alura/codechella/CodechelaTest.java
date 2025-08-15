package br.com.alura.codechella;

import br.com.alura.codechella.dto.EventoDto;
import br.com.alura.codechella.dto.EventoRequestDto;
import br.com.alura.codechella.enuns.TipoEvento;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.reactive.server.WebTestClient;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class CodechelaTest {

    @Autowired
    private WebTestClient webTestClient;
    private static EventoRequestDto request;

    @BeforeAll
    static void init() {
        request = new EventoRequestDto(
                TipoEvento.TEATRO,
                "Os Fantasmas",
                LocalDate.now(),
                "Peça de teatro do fantasma da opera");
    }

    @Test
    @DisplayName("Teste de Cadastro de novo Evento")
    void cadastraNovoEvento() {

        webTestClient.post().uri("/eventos")
                .bodyValue(request)
                .exchange()
                .expectStatus()
                .isCreated()
                .expectBody(EventoDto.class)
                .value(r -> {
                    assertNotNull(r.id());
                    assertEquals(r.descricao(), request.descricao());
                    assertEquals(r.tipo(), request.tipo());
                });
    }

    @Test
    @DisplayName("Teste de Buscar Evento por ID")
    void buscaEventoPorId() {
        webTestClient.get().uri("/eventos/1")
                .exchange()
                .expectStatus()
                .isOk()
                .expectBody(EventoDto.class)
                .value(r -> {
                    assertNotNull(r.id());
                    assertEquals(r.id(), 1);
                });
    }

    @Test
    @DisplayName("Teste de Busca Not Found")
    void buscarEventoNotFaound() {
        webTestClient.get().uri("/eventos/100")
                .exchange()
                .expectStatus()
                .isNotFound()
                .expectBody(EventoDto.class)
                .value(r -> {
                    assertNull(r.id());
                });
    }
}
