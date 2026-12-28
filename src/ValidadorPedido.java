import java.util.Locale;

public class ValidadorPedido {
    public String confirmar(String producto, int cantidad, double precioUnitario, int stockDisponible)
            throws NegocioException {
        if (producto == null || producto.trim().isEmpty()) {
            throw new DatosPedidoInvalidosException("producto", "El producto es obligatorio");
        }
        if (cantidad <= 0) {
            throw new DatosPedidoInvalidosException("cantidad", "La cantidad debe ser mayor que 0");
        }
        if (precioUnitario <= 0) {
            throw new DatosPedidoInvalidosException("precioUnitario", "El precio unitario debe ser mayor que 0");
        }
        if (cantidad > stockDisponible) {
            throw new StockInsuficienteException(producto.trim(), stockDisponible, cantidad);
        }

        double total = cantidad * precioUnitario;
        return String.format(Locale.US, "Pedido confirmado: %s x%d | Total: $%.2f", producto.trim(), cantidad, total);
    }
}
