package modelo;


 //Abstracción para reglas de descuento.
 //Para agregar una regla nueva se crea otra implementación sin modificar el código existente.

public interface ReglaDescuento {
    String getDescripcion();
    double aplicar(double total);
}
