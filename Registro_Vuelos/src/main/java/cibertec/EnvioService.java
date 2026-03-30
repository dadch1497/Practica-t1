
package cibertec;

public class EnvioService {
    public String chequearEnvio(String direccion, double peso, ZonaService zonaService) {
        if (zonaService.esRestringida(direccion)) {
            return "No permitir envios a zonas restringidas";
        } else {
            return peso > (double)50.0F ? "Envio con recargo" : "Envio procesado";
        }
    }
}
