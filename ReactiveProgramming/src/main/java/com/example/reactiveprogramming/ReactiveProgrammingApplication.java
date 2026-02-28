package com.example.reactiveprogramming;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;

@SpringBootApplication
public class ReactiveProgrammingApplication {

    public static void main(String[] args) {
        SpringApplication.run(ReactiveProgrammingApplication.class, args);
        Mono<String> monoGreeting = Mono.just("Hello Reactive World");
        monoGreeting.map(String::toUpperCase)
                .subscribe(System.out::println);
        Flux<String> names = Flux.just("Ram", "Shiva", "Amy", "Jesus");

        names.filter(name -> name.length()<=4)
                .map(String::toUpperCase)
                .subscribe(System.out::println);

        Flux<String> delayedGreetings = Flux.just("Ram", "Shiva", "Amy", "Jesus")
                .flatMap(name -> Mono.just("Hi "+name).delayElement(Duration.ofMillis(500)));

        delayedGreetings.subscribe(System.out::println);

        try{
            Thread.sleep(2000);
        }catch(InterruptedException interruptedException){
            Thread.currentThread().interrupt();
            System.out.println("Sleep Interrupted : "+interruptedException);
        }
        Flux<String> debugNames = Flux.just("Ram", "Shiva", "Amy", "Jesus");
        debugNames.log().map(String::toUpperCase).subscribe(System.out::println);

        Flux<String> debugNamesDetails = Flux.just("Ram", "Shiva", "Amy", "Jesus");
        debugNamesDetails.map(name -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            return name.toUpperCase();
        }).subscribe(System.out::println);

    }
}
