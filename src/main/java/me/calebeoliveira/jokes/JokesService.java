package me.calebeoliveira.jokes;

import io.micronaut.http.HttpRequest;
import io.micronaut.http.client.HttpClient;
import io.micronaut.http.client.annotation.Client;
import io.micronaut.json.tree.JsonNode;
import jakarta.inject.Singleton;
import org.reactivestreams.Publisher;
import reactor.core.publisher.Mono;

@Singleton
public class JokesService {

    private final JokesRepository jokesRepository;
    private final HttpClient client;

    public JokesService(JokesRepository jokesRepository,
                        @Client("https://api.chucknorris.io/") HttpClient client) {
        this.jokesRepository = jokesRepository;
        this.client = client;
    }

    public Publisher<Joke> list() {
        return jokesRepository.findAll();
    }

    public Publisher<Joke> generateAndPersistRandomJoke() {
        return Mono.from(client.retrieve(HttpRequest.GET("jokes/random"), JsonNode.class))
                .map(json ->
                        new Joke(json.get("id").getStringValue(), json.get("value").getStringValue()))
                .flatMap(joke -> {
                    return Mono.from(jokesRepository.save(joke));
                });
    }
}
