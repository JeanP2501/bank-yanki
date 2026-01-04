package com.bank.yanki.repository;

import com.bank.yanki.model.entity.Wallet;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

/**
 * Repositorio reactivo para la gestión de monederos Yanki.
 * Usa ReactiveMongoRepository de Spring pero convertimos a RxJava en el servicio.
 */
@Repository
public interface WalletRepository extends ReactiveMongoRepository<Wallet, String> {

    /**
     * Busca un monedero por número de teléfono.
     *
     * @param phoneNumber número de teléfono
     * @return Mono con el monedero encontrado
     */
    Mono<Wallet> findByPhoneNumber(String phoneNumber);

    /**
     * Verifica si existe un monedero con el número de teléfono dado.
     *
     * @param phoneNumber número de teléfono
     * @return Mono con true si existe, false en caso contrario
     */
    Mono<Boolean> existsByPhoneNumber(String phoneNumber);

    /**
     * Verifica si existe un monedero con el IMEI dado.
     *
     * @param imei IMEI del dispositivo
     * @return Mono con true si existe, false en caso contrario
     */
    Mono<Boolean> existsByImei(String imei);

    /**
     * Verifica si existe un monedero con el número de documento dado.
     *
     * @param documentNumber número de documento
     * @return Mono con true si existe, false en caso contrario
     */
    Mono<Boolean> existsByDocumentNumber(String documentNumber);

}