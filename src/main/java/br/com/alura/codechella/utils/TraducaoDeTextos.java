package br.com.alura.codechella.utils;

import br.com.alura.codechella.deepl.Traducao;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

public class TraducaoDeTextos {

    public static Mono<String> obterTraducao(String texto, String idioma) {

        WebClient cliente = WebClient.builder()
                .baseUrl("https://api-free.deepl.com/v2/translate")
                .build();


        MultiValueMap<String, String> req = new LinkedMultiValueMap<>();
        req.add("text", texto);
        req.add("target_lang", idioma.toUpperCase());

        String acess = "4eb8e8e3-16b7-4955-afdd-c979184ee22c:fx";
        String acesso = "DeepL-Auth-Key %s".formatted(acess);
        return cliente.post().header("Authorization", acesso)
                .body(BodyInserters.fromFormData(req))
                .retrieve()
                .bodyToMono(Traducao.class)
                .map(Traducao::getTexto);
    }
}
