package com.jerseys.backend.auth;

import com.jerseys.backend.config.AppProperties;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

/**
 * En desarrollo el front (Live Server, 5500) y la API (8080) están en direcciones distintas: al verificar
 * la cuenta hay que ir a la página del front, no a la API. (Cuando son la misma, como en producción,
 * lo prueba FlujoCompletoTest.)
 */
class EnlacesAlFrontTest {

    @Test
    void verificarRedirigeALaPaginaDelFrontYNoALaApi() {
        AppProperties props = new AppProperties(null, null, "http://localhost:8080", "http://localhost:5500/templates",
                null, null, null, null, null, null, null, null);
        AuthService authService = mock(AuthService.class);
        when(authService.verificar("abc")).thenReturn(AuthService.ResultadoVerificacion.CADUCADO);

        var respuesta = new AuthController(authService, null, props, null, null, null).verificar("abc");

        assertThat(respuesta.getHeaders().getLocation())
                .hasToString("http://localhost:5500/templates/verificacion.html?resultado=caducado");
    }
}
