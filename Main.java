import vista.CafeteriaGUI;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CafeteriaGUI().setVisible(true));
    }
}
