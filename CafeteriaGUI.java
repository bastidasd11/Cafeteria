package vista;

import modelo.DescuentoPorMonto;
import modelo.ReglaDescuento;
import persistencia.ConexionBD;

import javax.swing.*;
import java.awt.*;

// Vista: Interfaz.
public class CafeteriaGUI extends JFrame {
    private final JTextField txtMonto = new JTextField(10);
    private final JButton btnCalcular = new JButton("Calcular Descuento");
    private final JTextArea txtResultado = new JTextArea(10, 40);

    private final ReglaDescuento regla = new DescuentoPorMonto();
    private final ConexionBD bd = new ConexionBD();

    public CafeteriaGUI() {
        super("Descuentos - Cafetería");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT));
        arriba.add(new JLabel("Monto total ($):"));
        arriba.add(txtMonto);
        arriba.add(btnCalcular);

        txtResultado.setEditable(false);
        panel.add(arriba, BorderLayout.NORTH);
        panel.add(new JScrollPane(txtResultado), BorderLayout.CENTER);
        setContentPane(panel);

        // Al iniciar se da el intento de conexión a la BD
        txtResultado.append(bd.probarConexion() + "\n");

        // 1) obtener monto
        // 2) aplicar lambda
        // 3) mostrar en GUI
        btnCalcular.addActionListener(e -> {
            try {
                double total = Double.parseDouble(txtMonto.getText().trim().replace(',', '.'));
                if (total < 0) throw new NumberFormatException();
                double finalTotal = regla.aplicar(total);
                txtResultado.append(String.format(
                    "Total: $%.2f | Regla: %s | Total final: $%.2f%n",
                    total, regla.getDescripcion(), finalTotal));
                txtResultado.append(bd.guardarPedido(total, finalTotal) + "\n");
            } catch (NumberFormatException ex) {
                txtResultado.append("Ingrese un monto numérico válido.\n");
            }
        });

        pack();
        setLocationRelativeTo(null);
    }
}
