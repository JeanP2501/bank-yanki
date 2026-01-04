package com.bank.yanki.mapper;

import com.bank.yanki.model.CreateWalletRequest;
import com.bank.yanki.model.WalletResponse;
import com.bank.yanki.model.entity.Wallet;
import com.bank.yanki.model.enums.DocumentType;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;

/**
 * Mapper para convertir entre entidades y DTOs.
 */
@Component
public class WalletMapper {

    /**
     * Convierte un CreateWalletRequest a una entidad Wallet.
     *
     * @param request solicitud de creación
     * @return entidad Wallet
     */
    public Wallet toEntity(CreateWalletRequest request) {
        LocalDateTime now = LocalDateTime.now();

        return Wallet.builder()
                .documentType(DocumentType.fromCode(request.getDocumentType().toString())
                        .orElseThrow(() -> new IllegalArgumentException("Tipo de documento inválido")))
                .documentNumber(request.getDocumentNumber())
                .phoneNumber(request.getPhoneNumber())
                .imei(request.getImei())
                .email(request.getEmail())
                .createdAt(now)
                .updatedAt(now)
                .build();
    }

    /**
     * Convierte una entidad Wallet a WalletResponse.
     *
     * @param wallet entidad Wallet
     * @return respuesta con los datos del monedero
     */
    public WalletResponse toResponse(Wallet wallet) {
        WalletResponse response = new WalletResponse();
        response.setId(wallet.getId());
        response.setDocumentType(
                WalletResponse.DocumentTypeEnum.fromValue(wallet.getDocumentType().getCode())
        );
        response.setDocumentNumber(wallet.getDocumentNumber());
        response.setPhoneNumber(wallet.getPhoneNumber());
        response.setImei(wallet.getImei());
        response.setEmail(wallet.getEmail());
        response.setBalance(wallet.getBalance().doubleValue());
        response.setActive(wallet.getActive());
        response.setDebitAccountId(wallet.getDebitAccountId());
        response.setCreatedAt(toOffsetDateTime(wallet.getCreatedAt()));
        response.setUpdatedAt(toOffsetDateTime(wallet.getUpdatedAt()));

        return response;
    }

    /**
     * Convierte LocalDateTime a OffsetDateTime.
     *
     * @param localDateTime fecha local
     * @return fecha con offset
     */
    private OffsetDateTime toOffsetDateTime(LocalDateTime localDateTime) {
        if (localDateTime == null) {
            return null;
        }
        return localDateTime.atZone(ZoneId.systemDefault()).toOffsetDateTime();
    }
}
