package modelo;

// Interfaz funcional que recibe el total y devuelve el total final.
@FunctionalInterface
public interface CalculadorDescuento {
    double calcular(double total);
}
