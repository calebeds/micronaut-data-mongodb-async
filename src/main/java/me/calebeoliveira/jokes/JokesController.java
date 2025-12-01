package me.calebeoliveira.jokes;

import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import lombok.RequiredArgsConstructor;
import org.reactivestreams.Publisher;

@Controller("/jokes")
@RequiredArgsConstructor
class JokesController {

    private final JokesService jokesService;

    @Get
    Publisher<Joke> list() {
        return jokesService.list();
    }

    @Get("/random")
    Publisher<Joke> generateRandomJoke() {
        return jokesService.generateAndPersistRandomJoke();
    }
}
