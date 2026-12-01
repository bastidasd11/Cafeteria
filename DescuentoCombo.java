package modelo;

// 5 % si el total supera $25
public class DescuentoCombo implements ReglaDescuento {

    private final CalculadorDescuento calculador =
            total -> total > 25 ? total * 0.95 : total;

    @Override
    public String getDescripcion() { return "5 % adicional si el total supera $25"; }

    @Override
    public double aplicar(double total) { return calculador.calcular(total); }
}
