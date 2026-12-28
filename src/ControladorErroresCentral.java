import java.util.Locale;

public class ControladorErroresCentral {
    private final ValidadorPedido validador = new ValidadorPedido();

    public String procesarPedido(String producto, int cantidad, double precioUnitario, int stockDisponible) {
        try {
            String resultado = validador.confirmar(producto, cantidad, precioUnitario, stockDisponible);
            return "[200 OK] " + resultado;
        } catch (StockInsuficienteException e) {
            return "[409 " + e.getCodigoError() + "] " + e.getMessage();
        } catch (DatosPedidoInvalidosException e) {
            return "[400 " + e.getCampo().toUpperCase(Locale.US) + "] " + e.getMessage();
        } catch (NegocioException e) {
            return "[422 " + e.getCodigoError() + "] " + e.getMessage();
        }
    }
}
