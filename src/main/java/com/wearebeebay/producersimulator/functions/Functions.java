package com.wearebeebay.producersimulator.functions;

import com.wearebeebay.producersimulator.dtos.RandomValue;
import com.wearebeebay.producersimulator.utils.RandomValues;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.function.Consumer;
import java.util.function.Supplier;

@Configuration
public class Functions {



//    @Bean
//    public Supplier<Flux<RandomValue>> newRandomValue() {
//        return () -> Flux.just(RandomValues.rand());
//    }
//
//
//    @Bean
//    public Consumer<Flux<RandomValue>> newRandomValueConsumer() {
//        return randomValueFlux ->
//                randomValueFlux.subscribe(System.out::println);
//    }

    @Bean
    public Supplier<RandomValue> newRandomValue() {
        return RandomValues::rand;
    }

    @Bean
    public Consumer<RandomValue> newRandomValueConsumer() {
        return System.out::println;
    }


}
