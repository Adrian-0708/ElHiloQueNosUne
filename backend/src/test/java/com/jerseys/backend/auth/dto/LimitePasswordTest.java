package com.jerseys.backend.auth.dto;

import com.jerseys.backend.auth.dto.AuthDtos.RegistroRequest;
import com.jerseys.backend.auth.dto.AuthDtos.RestablecerPasswordRequest;
import com.jerseys.backend.cuenta.CuentaDtos.CambiarPasswordRequest;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

/** Contraseñas nuevas de 8 a 32 caracteres, el mismo límite que los formularios del front (maxlength="32"). */
class LimitePasswordTest {

    @ParameterizedTest
    @CsvSource({"7, false", "8, true", "32, true", "33, false"})
    void mismoLimiteEnRegistroRestablecerYCambiar(int largo, boolean vale) {
        String password = "a".repeat(largo);
        try (ValidatorFactory fabrica = Validation.buildDefaultValidatorFactory()) {
            Validator validador = fabrica.getValidator();
            assertThat(validador.validate(new RegistroRequest("ana@test.com", "Ana", password, true, true, true, null))
                    .isEmpty()).isEqualTo(vale);
            assertThat(validador.validate(new RestablecerPasswordRequest("token", password)).isEmpty()).isEqualTo(vale);
            assertThat(validador.validate(new CambiarPasswordRequest("la-de-antes", password)).isEmpty()).isEqualTo(vale);
        }
    }
}
