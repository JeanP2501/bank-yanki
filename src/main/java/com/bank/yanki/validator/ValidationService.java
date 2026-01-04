package com.bank.yanki.validator;

import com.bank.yanki.exception.InvalidInputException;
import com.bank.yanki.model.enums.DocumentType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.regex.Pattern;

/**
 * Servicio para validación de datos de entrada.
 */
@Slf4j
@Service
public class ValidationService {

    // Patrón para validar email
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
    );

    // Patrón para validar número de teléfono peruano (9 dígitos)
    private static final Pattern PHONE_PATTERN = Pattern.compile("^9\\d{8}$");

    // Patrón para validar IMEI (15 dígitos)
    private static final Pattern IMEI_PATTERN = Pattern.compile("^\\d{15}$");

    /**
     * Valida el tipo de documento.
     *
     * @param documentType tipo de documento
     * @throws InvalidInputException si el tipo de documento no es válido
     */
    public void validateDocumentType(String documentType) {
        if (documentType == null || documentType.isBlank()) {
            throw new InvalidInputException("El tipo de documento es obligatorio");
        }

        if (!DocumentType.isValid(documentType)) {
            throw new InvalidInputException(
                    "Tipo de documento inválido. Valores permitidos: DNI, RUC, FOREIGNERS_CARD, PASSPORT"
            );
        }
    }

    /**
     * Valida el número de documento según el tipo.
     *
     * @param documentType   tipo de documento
     * @param documentNumber número de documento
     * @throws InvalidInputException si el número de documento no es válido
     */
    public void validateDocumentNumber(String documentType, String documentNumber) {
        if (documentNumber == null || documentNumber.isBlank()) {
            throw new InvalidInputException("El número de documento es obligatorio");
        }

        DocumentType type = DocumentType.fromCode(documentType)
                .orElseThrow(() -> new InvalidInputException("Tipo de documento inválido"));

        if (!type.isValidDocument(documentNumber)) {
            throw new InvalidInputException(
                    String.format(
                            "Número de documento inválido para %s. Debe tener %d caracteres y formato válido",
                            type.getCode(),
                            type.getLength()
                    )
            );
        }
    }

    /**
     * Valida el número de teléfono.
     *
     * @param phoneNumber número de teléfono
     * @throws InvalidInputException si el número de teléfono no es válido
     */
    public void validatePhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.isBlank()) {
            throw new InvalidInputException("El número de teléfono es obligatorio");
        }

        if (!PHONE_PATTERN.matcher(phoneNumber).matches()) {
            throw new InvalidInputException(
                    "Número de teléfono inválido. Debe ser un número peruano de 9 dígitos comenzando con 9"
            );
        }
    }

    /**
     * Valida el correo electrónico.
     *
     * @param email correo electrónico
     * @throws InvalidInputException si el email no es válido
     */
    public void validateEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new InvalidInputException("El correo electrónico es obligatorio");
        }

        if (!EMAIL_PATTERN.matcher(email).matches()) {
            throw new InvalidInputException("Formato de correo electrónico inválido");
        }
    }

    /**
     * Valida el IMEI del dispositivo.
     *
     * @param imei IMEI del dispositivo
     * @throws InvalidInputException si el IMEI no es válido
     */
    public void validateImei(String imei) {
        if (imei == null || imei.isBlank()) {
            throw new InvalidInputException("El IMEI es obligatorio");
        }

        if (!IMEI_PATTERN.matcher(imei).matches()) {
            throw new InvalidInputException("IMEI inválido. Debe contener exactamente 15 dígitos");
        }
    }
}
