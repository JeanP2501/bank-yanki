package com.bank.yanki.service;

import com.bank.yanki.adapter.ReactorToRxJavaAdapter;
import com.bank.yanki.exception.WalletAlreadyExistsException;
import com.bank.yanki.mapper.WalletMapper;
import com.bank.yanki.model.CreateWalletRequest;
import com.bank.yanki.model.WalletResponse;
import com.bank.yanki.model.entity.Wallet;
import com.bank.yanki.repository.WalletRepository;
import com.bank.yanki.validator.ValidationService;
import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Single;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * Servicio para la gestión de monederos digitales Yanki usando RxJava 3.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class WalletService {

    private final WalletRepository walletRepository;
    private final WalletMapper walletMapper;
    private final ValidationService validationService;

    /**
     * Crea un nuevo monedero Yanki.
     *
     * @param request datos del monedero a crear
     * @return Single con la respuesta del monedero creado
     */
    public Single<WalletResponse> createWallet(CreateWalletRequest request) {
        log.info("Iniciando creación de monedero para phoneNumber: {}", request.getPhoneNumber());

        return Single.fromCallable(() -> {
                    validateRequest(request);
                    return request;
                })
                .flatMap(req -> checkIfWalletExists(req).andThen(Single.just(req)))
                .flatMap(this::saveWallet)
                .map(walletMapper::toResponse)
                .doOnSuccess(response -> log.info("Monedero creado exitosamente con ID: {}", response.getId()))
                .doOnError(error -> log.error("Error al crear monedero: {}", error.getMessage()));
    }

    /**
     * Valida los datos de la solicitud.
     *
     * @param request solicitud a validar
     */
    private void validateRequest(CreateWalletRequest request) {
        log.debug("Validando datos de entrada");

        validationService.validateDocumentType(request.getDocumentType().toString());
        validationService.validateDocumentNumber(request.getDocumentType().toString(), request.getDocumentNumber());
        validationService.validatePhoneNumber(request.getPhoneNumber());
        validationService.validateEmail(request.getEmail());
        validationService.validateImei(request.getImei());

        log.debug("Validación de datos completada exitosamente");
    }

    /**
     * Verifica si ya existe un monedero con los mismos datos únicos.
     *
     * @param request solicitud con los datos a verificar
     * @return Completable que completa si no existe, error si ya existe
     */
    private Completable checkIfWalletExists(CreateWalletRequest request) {
        log.debug("Verificando si el monedero ya existe");

        return ReactorToRxJavaAdapter.monoToSingle(walletRepository.existsByPhoneNumber(request.getPhoneNumber()))
                .flatMapCompletable(exists -> {
                    if (Boolean.TRUE.equals(exists)) {
                        log.warn("Ya existe un monedero con el número de teléfono: {}",
                                request.getPhoneNumber());
                        return Completable.error(new WalletAlreadyExistsException(
                                "Ya existe un monedero asociado a este número de teléfono"
                        ));
                    }
                    return ReactorToRxJavaAdapter.monoToSingle(walletRepository.existsByImei(request.getImei()))
                            .flatMapCompletable(imeiExists -> {
                                if (Boolean.TRUE.equals(imeiExists)) {
                                    log.warn("Ya existe un monedero con el IMEI: {}", request.getImei());
                                    return Completable.error(new WalletAlreadyExistsException(
                                            "Ya existe un monedero asociado a este dispositivo (IMEI)"
                                    ));
                                }
                                return ReactorToRxJavaAdapter.monoToSingle(
                                                walletRepository.existsByDocumentNumber(request.getDocumentNumber()))
                                        .flatMapCompletable(docExists -> {
                                            if (Boolean.TRUE.equals(docExists)) {
                                                log.warn("Ya existe un monedero con el número de documento: {}",
                                                        request.getDocumentNumber());
                                                return Completable.error(new WalletAlreadyExistsException(
                                                        "Ya existe un monedero asociado a este número de documento"
                                                ));
                                            }
                                            return Completable.complete();
                                        });
                            });
                });
    }

    /**
     * Guarda el monedero en la base de datos.
     *
     * @param request solicitud con los datos del monedero
     * @return Single con el monedero guardado
     */
    private Single<Wallet> saveWallet(CreateWalletRequest request) {
        log.debug("Guardando nuevo monedero en la base de datos");

        Wallet wallet = walletMapper.toEntity(request);
        return ReactorToRxJavaAdapter.monoToSingle(walletRepository.save(wallet));
    }
}
