package com.bank.yanki.model.entity;

import com.bank.yanki.model.enums.DocumentType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Entidad que representa un monedero digital Yanki.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "wallets")
public class Wallet {

    @Id
    private String id;

    private DocumentType documentType;

    @Indexed(unique = true)
    private String documentNumber;

    @Indexed(unique = true)
    private String phoneNumber;

    @Indexed(unique = true)
    private String imei;

    private String email;

    @Builder.Default
    private BigDecimal balance = BigDecimal.ZERO;

    @Builder.Default
    private Boolean active = true;

    private String debitAccountId;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}
