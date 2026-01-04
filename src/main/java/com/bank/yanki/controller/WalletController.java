package com.bank.yanki.controller;

import com.bank.yanki.api.YankiWalletApi;
import com.bank.yanki.model.CreateWalletRequest;
import com.bank.yanki.model.WalletResponse;
import com.bank.yanki.service.WalletService;
import io.reactivex.rxjava3.core.Single;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador REST para la gestión de monederos Yanki usando RxJava 3.
 */
@Slf4j
@RestController
@RequiredArgsConstructor
public class WalletController implements YankiWalletApi {

    private final WalletService walletService;

    /**
     * Crea un nuevo monedero Yanki.
     *
     * @param createWalletRequest datos del monedero a crear
     * @return Single con ResponseEntity conteniendo el monedero creado
     */
    @Override
    public ResponseEntity<WalletResponse> createWallet(CreateWalletRequest createWalletRequest) {

        log.info("Recibida solicitud para crear monedero Yanki");

        WalletResponse response = walletService.createWallet(createWalletRequest)
                .doOnSuccess(r -> log.info("Monedero creado exitosamente"))
                .doOnError(error -> log.error("Error al procesar solicitud de creación: {}",
                        error.getMessage()))
                .blockingGet();

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
