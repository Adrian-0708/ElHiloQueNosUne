package com.jerseys.backend.jersey;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.time.Clock;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.TransactionCallback;
import org.springframework.transaction.support.TransactionOperations;

import com.jerseys.backend.comun.ApiException;
import com.jerseys.backend.config.AppProperties;
import com.jerseys.backend.correo.CorreoService;
import com.jerseys.backend.fase.FaseService;
import com.jerseys.backend.imagen.AlmacenImagenes;
import com.jerseys.backend.imagen.ProcesadorImagenes;
import com.jerseys.backend.usuario.Rol;
import com.jerseys.backend.usuario.Usuario;
import com.jerseys.backend.usuario.UsuarioRepository;

/** Las fotos se analizan FUERA de la transacción (ver JerseyService.subir). */
class SubirJerseyTest {

    private final AtomicBoolean enTransaccion = new AtomicBoolean();
    private final TransactionOperations transaccion = new TransactionOperations() {
        @Override
        public <T> T execute(TransactionCallback<T> accion) {
            enTransaccion.set(true);
            try {
                return accion.doInTransaction(mock(TransactionStatus.class));
            } finally {
                enTransaccion.set(false);
            }
        }
    };

    private final UsuarioRepository usuarios = mock(UsuarioRepository.class);
    private final ProcesadorImagenes procesador = mock(ProcesadorImagenes.class);
    private final AlmacenImagenes almacen = mock(AlmacenImagenes.class);
    private final Usuario usuario = mock(Usuario.class);
    private final MockMultipartFile foto = new MockMultipartFile("foto", new byte[] {1});

    private JerseyService servicio;

    @BeforeEach
    void preparar() {
        servicio = new JerseyService(mock(JerseyRepository.class), usuarios, mock(FaseService.class), procesador,
                almacen, mock(CorreoService.class), mock(AppProperties.class), Clock.systemUTC(), transaccion);
        when(usuarios.findByIdBloqueando(1L)).thenReturn(Optional.of(usuario));
        when(usuario.getRol()).thenReturn(Rol.USUARIO);
        when(usuario.puedeIniciarSesion()).thenReturn(true);
    }

    @Test
    void analizarLaFotoNoOcupaUnaConexionALaBaseDeDatos() {
        when(procesador.procesar(foto)).thenAnswer(i -> {
            assertThat(enTransaccion).isFalse();
            throw ApiException.peticionInvalida("FOTO_CON_CARA", "Se ve una cara");
        });

        assertThatThrownBy(() -> servicio.subir(1L, foto, null)).hasMessage("Se ve una cara");
        verify(procesador).procesar(any());
        verifyNoInteractions(almacen);
    }

    @Test
    void siBorraLaCuentaMientrasSeAnalizaLaFotoNoSeGuardaNada() {
        when(procesador.procesar(foto)).thenAnswer(i -> {
            when(usuario.puedeIniciarSesion()).thenReturn(false);
            return new byte[] {1};
        });

        assertThatThrownBy(() -> servicio.subir(1L, foto, null)).hasMessage("Usuario no encontrado");
        verifyNoInteractions(almacen);
    }
}
