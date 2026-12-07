package taxicorte2;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import vista.FrmPrincipal;

public class Main {

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // se usa el look and feel por defecto
        }
        SwingUtilities.invokeLater(() -> new FrmPrincipal().setVisible(true));
    }
}
