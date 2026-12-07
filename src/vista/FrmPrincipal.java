package vista;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.beans.PropertyVetoException;
import java.net.URL;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JDesktopPane;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.KeyStroke;
import taxicorte2.DatosEstudiante;

/**
 * Ventana principal con el menu Inicio y Configuracion.
 */
public class FrmPrincipal extends JFrame {

    private final JDesktopPane escritorio = new JDesktopPane();
    private FrmPropietario frmPropietario;

    public FrmPrincipal() {
        super("Alquiler de Vehiculos - TaxiCorte2");
        setSize(1000, 680);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                salir();
            }
        });
        escritorio.setBackground(new Color(0x37474F));
        setContentPane(escritorio);
        setJMenuBar(crearMenu());
    }

    private JMenuBar crearMenu() {
        JMenuBar barra = new JMenuBar();

        // ---- Menu Inicio ----
        JMenu mnuInicio = new JMenu("Inicio");
        mnuInicio.setIcon(icono("inicio"));
        mnuInicio.setMnemonic(KeyEvent.VK_I);

        JMenuItem itmPropietario = new JMenuItem("Propietario", icono("propietario"));
        itmPropietario.addActionListener(this::abrirPropietario);

        JMenuItem itmTaxis = new JMenuItem("Taxis", icono("taxi"));
        itmTaxis.addActionListener(e -> enConstruccion("Taxis"));

        JMenuItem itmClientes = new JMenuItem("Clientes", icono("clientes"));
        itmClientes.addActionListener(e -> enConstruccion("Clientes"));

        mnuInicio.add(itmPropietario);
        mnuInicio.add(itmTaxis);
        mnuInicio.addSeparator();
        mnuInicio.add(itmClientes);

        // ---- Menu Configuracion ----
        JMenu mnuConfig = new JMenu("Configuración");
        mnuConfig.setIcon(icono("configuracion"));
        mnuConfig.setMnemonic(KeyEvent.VK_C);

        JMenuItem itmUsuarios = new JMenuItem("Usuarios", icono("usuarios"));
        itmUsuarios.addActionListener(e -> enConstruccion("Usuarios"));

        JMenuItem itmClave = new JMenuItem("Cambio de Clave", icono("clave"));
        itmClave.addActionListener(e -> enConstruccion("Cambio de Clave"));

        JMenuItem itmAcerca = new JMenuItem("Acerca De", icono("acerca"));
        itmAcerca.addActionListener(e -> acercaDe());

        JMenuItem itmSalir = new JMenuItem("Salir", icono("salir"));
        // Combinacion de teclas Control + Alt + S
        itmSalir.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S,
                KeyEvent.CTRL_DOWN_MASK | KeyEvent.ALT_DOWN_MASK));
        itmSalir.addActionListener(e -> salir());

        mnuConfig.add(itmUsuarios);
        mnuConfig.add(itmClave);
        mnuConfig.add(itmAcerca);
        mnuConfig.add(itmSalir);

        barra.add(mnuInicio);
        barra.add(mnuConfig);
        return barra;
    }

    private Icon icono(String nombre) {
        URL url = getClass().getResource("/iconos/" + nombre + ".png");
        return url == null ? null : new ImageIcon(url);
    }

    private void abrirPropietario(ActionEvent e) {
        if (frmPropietario == null || frmPropietario.isClosed()) {
            frmPropietario = new FrmPropietario();
            escritorio.add(frmPropietario);
            frmPropietario.setLocation(
                    Math.max(0, (escritorio.getWidth() - frmPropietario.getWidth()) / 2),
                    Math.max(0, (escritorio.getHeight() - frmPropietario.getHeight()) / 2));
            frmPropietario.setVisible(true);
        }
        mostrarAlFrente(frmPropietario);
    }

    private void mostrarAlFrente(JInternalFrame f) {
        try {
            f.setIcon(false);
            f.setSelected(true);
        } catch (PropertyVetoException ex) {
            // se ignora
        }
        f.toFront();
    }

    private void enConstruccion(String opcion) {
        JOptionPane.showMessageDialog(this, "La opción \"" + opcion + "\" está en construcción.",
                opcion, JOptionPane.INFORMATION_MESSAGE, icono("inicio"));
    }

    private void acercaDe() {
        JOptionPane.showMessageDialog(this,
                DatosEstudiante.datosCurso() + "\n\n" + DatosEstudiante.datosEstudiante(),
                "Acerca De", JOptionPane.INFORMATION_MESSAGE, icono("acerca"));
    }

    /** Muestra los datos del estudiante y cierra el programa con el boton Finalizar. */
    private void salir() {
        Object[] opciones = {"Finalizar"};
        int r = JOptionPane.showOptionDialog(this,
                DatosEstudiante.datosEstudiante(),
                "Salir", JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE,
                icono("salir"), opciones, opciones[0]);
        if (r == 0) {
            System.exit(0);
        }
    }
}
