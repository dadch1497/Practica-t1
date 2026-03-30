package cibertec;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
class EnvioServiceTest {

    @Test
    void testEnvioProhibido() {
        ZonaService zonaMock = (ZonaService) Mockito.mock(ZonaService.class);
        Mockito.when(zonaMock.esRestringida("Zona Prohibida")).thenReturn(true);
        EnvioService service = new EnvioService();

        // Quitamos la tilde a "envios" para que sea igual al return del service
        Assertions.assertEquals("No permitir envios a zonas restringidas", service.chequearEnvio("Zona Prohibida", 10.0, zonaMock));
    }

    @Test
    void testEnvioConRecargo() {
        ZonaService zonaMock = (ZonaService)Mockito.mock(ZonaService.class);
        Mockito.when(zonaMock.esRestringida("Arequipa")).thenReturn(false);
        EnvioService service = new EnvioService();
        String resultado = service.chequearEnvio("Arequipa", (double)60.0F, zonaMock);
        Assertions.assertEquals("Envio con recargo", resultado);
    }
}