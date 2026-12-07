package vista;

import datos.PropietarioDAO;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.SQLException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import modelo.Propietario;

/**
 * CRUD de Propietario: carga los datos de la BD en un arreglo, muestra el
 * registro actual en el formulario, los lista en una tabla, permite
 * desplazarse, crear (guardar / cancelar) y eliminar.
 */
public class FrmPropietario extends JInternalFrame {

    private final PropietarioDAO dao = new PropietarioDAO();
    private Propietario[] propietarios = new Propietario[0];   // ARREGLO con los datos
    private int posicion = -1;
    private boolean modoNuevo = false;

    // Formulario
    private final JTextField txtCodigo = new JTextField(8);
    private final JTextField txtCedula = new JTextField(15);
    private final JTextField txtNombre = new JTextField(22);
    private final JTextField txtDireccion = new JTextField(22);
    private final JTextField txtTelefono = new JTextField(15);
    private final JComboBox<String> cboSexo = new JComboBox<>(new String[]{"MASCULINO", "FEMENINO"});
    private final JTextField txtPeso = new JTextField(8);
    private final JTextField txtEstatura = new JTextField(8);
    private final JComboBox<String> cboEstado = new JComboBox<>();
    private final JLabel lblRegistro = new JLabel(" ");

    // Botones
    private final JButton btnInicio = new JButton("|< Inicio");
    private final JButton btnAnterior = new JButton("< Anterior");
    private final JButton btnSiguiente = new JButton("Siguiente >");
    private final JButton btnFinal = new JButton("Final >|");
    private final JButton btnNuevo = new JButton("Nuevo");
    private final JButton btnGuardar = new JButton("Guardar");
    private final JButton btnCancelar = new JButton("Cancelar");
    private final JButton btnEliminar = new JButton("Eliminar");

    // Tabla
    private final DefaultTableModel modelo = new DefaultTableModel(
            new String[]{"Código", "Cédula", "Nombre", "Dirección", "Teléfono",
                "Sexo", "Peso", "Estatura", "Estado"}, 0) {
        @Override
        public boolean isCellEditable(int fila, int columna) {
            return false;
        }
    };
    private final JTable tabla = new JTable(modelo);

    public FrmPropietario() {
        super("Gestión de Propietarios", true, true, true, true);
        setFrameIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/propietario.png")));
        construirInterfaz();
        cargarEstados();
        cargarDatos();
        pack();
    }

    private void construirInterfaz() {
        // ----- Formulario -----
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Datos del propietario"));
        txtCodigo.setEditable(false);
        int f = 0;
        agregar(form, "Código:", txtCodigo, 0, f);
        agregar(form, "Cédula:", txtCedula, 2, f++);
        agregar(form, "Nombre:", txtNombre, 0, f);
        agregar(form, "Dirección:", txtDireccion, 2, f++);
        agregar(form, "Teléfono:", txtTelefono, 0, f);
        agregar(form, "Sexo:", cboSexo, 2, f++);
        agregar(form, "Peso (kg):", txtPeso, 0, f);
        agregar(form, "Estatura (m):", txtEstatura, 2, f++);
        agregar(form, "Estado:", cboEstado, 0, f);
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 2;
        c.gridy = f;
        c.gridwidth = 2;
        c.anchor = GridBagConstraints.WEST;
        c.insets = new Insets(4, 6, 4, 6);
        form.add(lblRegistro, c);

        // ----- Botones de desplazamiento -----
        JPanel nav = new JPanel(new FlowLayout(FlowLayout.CENTER));
        nav.add(btnInicio);
        nav.add(btnAnterior);
        nav.add(btnSiguiente);
        nav.add(btnFinal);

        // ----- Botones CRUD -----
        JPanel crud = new JPanel(new FlowLayout(FlowLayout.CENTER));
        crud.add(btnNuevo);
        crud.add(btnGuardar);
        crud.add(btnCancelar);
        crud.add(btnEliminar);

        JPanel botones = new JPanel(new BorderLayout());
        botones.add(nav, BorderLayout.NORTH);
        botones.add(crud, BorderLayout.SOUTH);

        JPanel arriba = new JPanel(new BorderLayout());
        arriba.add(form, BorderLayout.CENTER);
        arriba.add(botones, BorderLayout.SOUTH);

        // ----- Tabla -----
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.getTableHeader().setReorderingAllowed(false);
        tabla.getSelectionModel().addListSelectionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (!e.getValueIsAdjusting() && !modoNuevo && fila >= 0 && fila != posicion) {
                mostrar(fila);
            }
        });
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createTitledBorder("Listado de propietarios"));
        scroll.setPreferredSize(new java.awt.Dimension(820, 220));

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(arriba, BorderLayout.NORTH);
        getContentPane().add(scroll, BorderLayout.CENTER);

        // ----- Eventos -----
        btnInicio.addActionListener(e -> mostrar(0));
        btnAnterior.addActionListener(e -> mostrar(posicion - 1));
        btnSiguiente.addActionListener(e -> mostrar(posicion + 1));
        btnFinal.addActionListener(e -> mostrar(propietarios.length - 1));
        btnNuevo.addActionListener(e -> nuevo());
        btnGuardar.addActionListener(e -> guardar());
        btnCancelar.addActionListener(e -> cancelar());
        btnEliminar.addActionListener(e -> eliminar());
    }

    private void agregar(JPanel panel, String etiqueta, JComponent campo, int col, int fila) {
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 6, 4, 6);
        c.gridx = col;
        c.gridy = fila;
        c.anchor = GridBagConstraints.EAST;
        panel.add(new JLabel(etiqueta), c);
        c.gridx = col + 1;
        c.anchor = GridBagConstraints.WEST;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        panel.add(campo, c);
    }

    // ================== Carga de datos ==================

    private void cargarEstados() {
        try {
            for (String estado : dao.listarEstados()) {
                cboEstado.addItem(estado);
            }
        } catch (SQLException ex) {
            error("No se pudieron cargar los estados", ex);
        }
    }

    /** Lee la BD, guarda en el arreglo, llena la tabla y muestra el primer registro. */
    private void cargarDatos() {
        try {
            propietarios = dao.listar();
        } catch (SQLException ex) {
            propietarios = new Propietario[0];
            error("No se pudieron cargar los propietarios", ex);
        }
        modelo.setRowCount(0);
        for (Propietario p : propietarios) {
            modelo.addRow(new Object[]{p.getCodigo(), p.getCedula(), p.getNombre(),
                p.getDireccion(), p.getTelefono(), p.getSexo(),
                numero(p.getPeso()), numero(p.getEstatura()), texto(p.getEstado())});
        }
        posicion = -1;
        if (propietarios.length > 0) {
            mostrar(0);
        } else {
            limpiar();
            actualizarBotones();
        }
    }

    /** Muestra en el formulario el registro de la posicion indicada del arreglo. */
    private void mostrar(int i) {
        if (propietarios.length == 0) {
            return;
        }
        i = Math.max(0, Math.min(i, propietarios.length - 1));
        posicion = i;
        Propietario p = propietarios[i];
        txtCodigo.setText(String.valueOf(p.getCodigo()));
        txtCedula.setText(p.getCedula());
        txtNombre.setText(p.getNombre());
        txtDireccion.setText(p.getDireccion());
        txtTelefono.setText(p.getTelefono());
        cboSexo.setSelectedItem(p.getSexo());
        txtPeso.setText(numero(p.getPeso()));
        txtEstatura.setText(numero(p.getEstatura()));
        if (p.getEstado() == null) {
            cboEstado.setSelectedIndex(-1);
        } else {
            cboEstado.setSelectedItem(p.getEstado());
        }
        lblRegistro.setText("Registro " + (i + 1) + " de " + propietarios.length);
        tabla.setRowSelectionInterval(i, i);
        tabla.scrollRectToVisible(tabla.getCellRect(i, 0, true));
        actualizarBotones();
    }

    // ================== Crear ==================

    private void nuevo() {
        int codigo;
        try {
            codigo = dao.siguienteCodigo();
        } catch (SQLException ex) {
            error("No se pudo obtener el siguiente código", ex);
            return;
        }
        modoNuevo = true;
        limpiar();
        txtCodigo.setText(String.valueOf(codigo));
        cboSexo.setSelectedIndex(0);
        if (cboEstado.getItemCount() > 0) {
            cboEstado.setSelectedIndex(0);
        }
        lblRegistro.setText("Nuevo registro");
        tabla.clearSelection();
        actualizarBotones();
        txtCedula.requestFocus();
    }

    private void guardar() {
        String cedula = txtCedula.getText().trim();
        String nombre = txtNombre.getText().trim().toUpperCase();
        String direccion = txtDireccion.getText().trim().toUpperCase();
        String telefono = txtTelefono.getText().trim();
        if (cedula.isEmpty() || nombre.isEmpty() || direccion.isEmpty() || telefono.isEmpty()) {
            aviso("Cédula, nombre, dirección y teléfono son obligatorios.");
            return;
        }
        for (Propietario p : propietarios) {
            if (cedula.equals(p.getCedula())) {
                aviso("Ya existe un propietario con la cédula " + cedula + ".");
                return;
            }
        }
        double peso, estatura;
        try {
            peso = leerNumero(txtPeso.getText());
            estatura = leerNumero(txtEstatura.getText());
        } catch (NumberFormatException ex) {
            aviso("Peso y estatura deben ser números (ej: 70.5 y 1.75).");
            return;
        }
        Propietario p = new Propietario(Integer.parseInt(txtCodigo.getText()), cedula, nombre,
                direccion, telefono, (String) cboSexo.getSelectedItem(), peso, estatura,
                (String) cboEstado.getSelectedItem());
        try {
            dao.insertar(p);
        } catch (SQLException ex) {
            error("No se pudo guardar el propietario", ex);
            return;
        }
        modoNuevo = false;
        cargarDatos();
        mostrar(indiceDe(p.getCodigo()));
        JOptionPane.showMessageDialog(this, "Propietario guardado correctamente.\n\n" + p.mostrarDatos(),
                "Guardar", JOptionPane.INFORMATION_MESSAGE);
    }

    private void cancelar() {
        modoNuevo = false;
        if (propietarios.length > 0) {
            mostrar(Math.max(posicion, 0));
        } else {
            limpiar();
            actualizarBotones();
        }
    }

    // ================== Eliminar ==================

    private void eliminar() {
        if (posicion < 0 || posicion >= propietarios.length) {
            return;
        }
        Propietario p = propietarios[posicion];
        int r = JOptionPane.showConfirmDialog(this,
                "¿Desea eliminar al propietario " + p.getNombre() + " (cédula " + p.getCedula() + ")?",
                "Eliminar", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (r != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            dao.eliminar(p.getCodigo());
        } catch (SQLException ex) {
            if (ex.getMessage() != null && ex.getMessage().contains("FOREIGN KEY")) {
                aviso("No se puede eliminar: el propietario tiene vehículos registrados.");
            } else {
                error("No se pudo eliminar el propietario", ex);
            }
            return;
        }
        int anterior = posicion;
        cargarDatos();
        if (propietarios.length > 0) {
            mostrar(Math.min(anterior, propietarios.length - 1));
        }
        JOptionPane.showMessageDialog(this, "Propietario eliminado.", "Eliminar",
                JOptionPane.INFORMATION_MESSAGE);
    }

    // ================== Utilidades ==================

    private void actualizarBotones() {
        boolean hay = propietarios.length > 0;
        boolean ver = !modoNuevo;
        btnInicio.setEnabled(ver && hay && posicion > 0);
        btnAnterior.setEnabled(ver && hay && posicion > 0);
        btnSiguiente.setEnabled(ver && hay && posicion < propietarios.length - 1);
        btnFinal.setEnabled(ver && hay && posicion < propietarios.length - 1);
        btnNuevo.setEnabled(ver);
        btnEliminar.setEnabled(ver && hay);
        btnGuardar.setEnabled(modoNuevo);
        btnCancelar.setEnabled(modoNuevo);
        tabla.setEnabled(ver);
        // los campos solo se editan cuando se esta creando un registro
        for (JTextField t : new JTextField[]{txtCedula, txtNombre, txtDireccion, txtTelefono, txtPeso, txtEstatura}) {
            t.setEditable(modoNuevo);
        }
        cboSexo.setEnabled(modoNuevo);
        cboEstado.setEnabled(modoNuevo);
    }

    private void limpiar() {
        for (JTextField t : new JTextField[]{txtCodigo, txtCedula, txtNombre, txtDireccion, txtTelefono, txtPeso, txtEstatura}) {
            t.setText("");
        }
        cboEstado.setSelectedIndex(-1);
        lblRegistro.setText(" ");
    }

    private int indiceDe(int codigo) {
        for (int i = 0; i < propietarios.length; i++) {
            if (propietarios[i].getCodigo() == codigo) {
                return i;
            }
        }
        return 0;
    }

    private static double leerNumero(String s) {
        s = s.trim().replace(',', '.');
        if (s.isEmpty()) {
            return 0;
        }
        double v = Double.parseDouble(s);
        if (v < 0) {
            throw new NumberFormatException();
        }
        return v;
    }

    private static String numero(double v) {
        return v > 0 ? String.valueOf(v) : "";
    }

    private static String texto(String s) {
        return s == null ? "" : s;
    }

    private void aviso(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Atención", JOptionPane.WARNING_MESSAGE);
    }

    private void error(String msg, Exception ex) {
        JOptionPane.showMessageDialog(this, msg + ":\n" + ex.getMessage(), "Error",
                JOptionPane.ERROR_MESSAGE);
    }
}
