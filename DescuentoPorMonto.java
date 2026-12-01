package modelo;

// Si el total es mayor a $10 se aplica 15 %, de lo contrario 0 %
public class DescuentoPorMonto implements ReglaDescuento {

    // Expresión lambda que implementa la interfaz funcional
    private final CalculadorDescuento calculador =
            total -> total > 10 ? total * (1 - 0.15) : total;

    @Override
    public String getDescripcion() {
        return "15 % si el total es mayor a $10";
    }

    @Override
    public double aplicar(double total) {
        return calculador.calcular(total);
    }
}
