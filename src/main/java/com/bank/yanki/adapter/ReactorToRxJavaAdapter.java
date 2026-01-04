package com.bank.yanki.adapter;

import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Maybe;
import io.reactivex.rxjava3.core.Single;
import reactor.adapter.rxjava.RxJava3Adapter;
import reactor.core.publisher.Mono;

/**
 * Adaptador para convertir entre Reactor (Mono) y RxJava 3.
 */
public class ReactorToRxJavaAdapter {

    /**
     * Convierte Mono a Single (cuando sabemos que hay valor).
     */
    public static <T> Single<T> monoToSingle(Mono<T> mono) {
        return RxJava3Adapter.monoToSingle(mono);
    }

    /**
     * Convierte Mono a Maybe (puede o no tener valor).
     */
    public static <T> Maybe<T> monoToMaybe(Mono<T> mono) {
        return RxJava3Adapter.monoToMaybe(mono);
    }

    /**
     * Convierte Mono<Void> a Completable.
     */
    public static Completable monoToCompletable(Mono<Void> mono) {
        return RxJava3Adapter.monoToCompletable(mono);
    }

    /**
     * Convierte Single a Mono.
     */
    public static <T> Mono<T> singleToMono(Single<T> single) {
        return RxJava3Adapter.singleToMono(single);
    }

    /**
     * Convierte Maybe a Mono.
     */
    public static <T> Mono<T> maybeToMono(Maybe<T> maybe) {
        return RxJava3Adapter.maybeToMono(maybe);
    }

    /**
     * Convierte Completable a Mono.
     */
    public static Mono<Void> completableToMono(Completable completable) {
        return RxJava3Adapter.completableToMono(completable);
    }

}