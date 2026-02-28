package com.example.reactiveprogramming.router;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.Map;

@Component
public class AppHandler {

    public Mono<ServerResponse> getStats(ServerRequest request) {
        return Mono.delay(Duration.ofMillis(500)) // async non-blocking delay
                .map(t -> Map.of("status", "OK", "time", System.currentTimeMillis()))
                .flatMap(body -> ServerResponse.ok().bodyValue(body));
    }

    public Mono<ServerResponse> streamLiveUpdates(ServerRequest request) {
        Flux<String> stream = Flux.interval(Duration.ofSeconds(1))
                .map(t -> "Update #" + t);
        return ServerResponse.ok() .contentType(MediaType.TEXT_EVENT_STREAM)
                .body(stream, String.class);
    }

    private final WebClient webClient = WebClient.create("https://api.example.com");

    public Mono<ServerResponse> callExternalApi(ServerRequest request) {
        return webClient.get() .uri("/data")
                .retrieve() .bodyToMono(String.class)
                .onErrorResume(ex -> Mono.just("Fallback: external API unavailable"))
                .flatMap(body -> ServerResponse.ok().bodyValue(body));
    }
}
