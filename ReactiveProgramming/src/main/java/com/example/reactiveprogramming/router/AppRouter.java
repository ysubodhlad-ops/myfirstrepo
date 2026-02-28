package com.example.reactiveprogramming.router;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

@Configuration
public class AppRouter {

    @Bean
    public RouterFunction<ServerResponse> routes(AppHandler appHandler){
        return RouterFunctions.route() .GET("/stats", appHandler::getStats) // JSON one-shot
                .GET("/live", appHandler::streamLiveUpdates) // SSE stream
                .GET("/external", appHandler::callExternalApi).build(); // async
    }
}
