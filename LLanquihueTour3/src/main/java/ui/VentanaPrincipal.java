package ui;

import data.GestorEntidades;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import model.Cliente;
import model.Direccion;
import model.GuiaTuristico;
import model.PaqueteTuristico;
import model.Proveedor;
import model.Registrable;
import model.Reserva;
import model.Rut;
import model.RutInvalidoException;
import model.Vehiculo;

/**
 * Interfaz grafica JFrame v2.0 para Llanquihue Tour.
 */
public class VentanaPrincipal extends JFrame {

    private static final String ARCHIVO_DATOS = "llanquihue_v2.txt";

    private final GestorEntidades gestor = new GestorEntidades();

    private final JComboBox<String> cmbTipo = new JComboBox<>(new String[]{
            "Cliente",
            "GuiaTuristico",
            "Proveedor",
            "Vehiculo",
            "PaqueteTuristico",
            "Reserva"
    });
    private final JTextField txtClave = new JTextField();
    private final JTextField txtNombreOTitulo = new JTextField();
    private final JTextField txtCalleOHorario = new JTextField();
    private final JTextField txtComunaORef = new JTextField();
    private final JLabel lblExtra1 = new JLabel("Correo:");
    private final JTextField txtExtra1 = new JTextField();
    private final JLabel lblExtra2 = new JLabel("Telefono:");
    private final JTextField txtExtra2 = new JTextField();
    private final JLabel lblResumen = new JLabel("Sin registros");
    private final JTextArea txtSalida = new JTextArea(14, 66);

    public VentanaPrincipal() {
        super("Llanquihue TourApp v2.0");
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        cargarInicial();

        JPanel form = new JPanel(new GridLayout(4, 4, 6, 6));
        form.setBorder(BorderFactory.createEmptyBorder(8, 8, 0, 8));

        form.add(new JLabel("Tipo:"));
        form.add(cmbTipo);
        form.add(new JLabel("RUT / Codigo / Folio:"));
        form.add(txtClave);

        form.add(new JLabel("Nombre / Titulo:"));
        form.add(txtNombreOTitulo);
        form.add(new JLabel("Calle / Horario:"));
        form.add(txtCalleOHorario);

        form.add(new JLabel("Comuna / Ref.:"));
        form.add(txtComunaORef);
        form.add(lblExtra1);
        form.add(txtExtra1);

        form.add(lblExtra2);
        form.add(txtExtra2);
        form.add(new JLabel(""));
        form.add(new JLabel(""));

        JButton btnCrear = new JButton("Crear Registro");
        JButton btnBuscar = new JButton("Buscar");
        JButton btnVerTodo = new JButton("Ver Todo");
        JButton btnHistorial = new JButton("Historial");
        JButton btnGuardar = new JButton("Guardar");

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 0));
        botones.add(btnCrear);
        botones.add(btnBuscar);
        botones.add(btnVerTodo);
        botones.add(btnHistorial);
        botones.add(btnGuardar);

        lblResumen.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));

        JPanel norte = new JPanel(new BorderLayout(6, 6));
        norte.add(form, BorderLayout.NORTH);
        norte.add(botones, BorderLayout.CENTER);
        norte.add(lblResumen, BorderLayout.SOUTH);

        txtSalida.setEditable(false);
        JScrollPane scroll = new JScrollPane(txtSalida);
        scroll.setBorder(BorderFactory.createTitledBorder("Detalle del sistema"));

        add(norte, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        cmbTipo.addActionListener(e -> actualizarCampos());
        btnCrear.addActionListener(e -> crearRegistro());
        btnBuscar.addActionListener(e -> buscarEmergente());
        btnVerTodo.addActionListener(e -> refrescar(false));
        btnHistorial.addActionListener(e -> refrescar(true));
        btnGuardar.addActionListener(e -> guardar(true));

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                guardar(false);
                dispose();
            }
        });

        actualizarCampos();
        refrescar(false);
        pack();
        setLocationRelativeTo(null);
    }

    private void actualizarCampos() {
        String tipo = (String) cmbTipo.getSelectedItem();
        switch (tipo) {
            case "GuiaTuristico" -> {
                lblExtra1.setText("Idioma:");
                lblExtra2.setText("Anios exp.:");
            }
            case "Proveedor" -> {
                lblExtra1.setText("Rubro:");
                lblExtra2.setText("Tarifa base:");
            }
            case "Vehiculo" -> {
                lblExtra1.setText("Capacidad pax:");
                lblExtra2.setText("RUT resp.:");
            }
            case "PaqueteTuristico" -> {
                lblExtra1.setText("Precio:");
                lblExtra2.setText("RUT guia:");
            }
            case "Reserva" -> {
                lblExtra1.setText("Cupos:");
                lblExtra2.setText("Precio unit.:");
            }
            default -> {
                lblExtra1.setText("Correo:");
                lblExtra2.setText("Telefono:");
            }
        }
    }

    private void crearRegistro() {
        String tipo = (String) cmbTipo.getSelectedItem();
        String clave = txtClave.getText().trim();
        String campoA = txtNombreOTitulo.getText().trim();
        String campoB = txtCalleOHorario.getText().trim();
        String campoC = txtComunaORef.getText().trim();
        String e1 = txtExtra1.getText().trim();
        String e2 = txtExtra2.getText().trim();

        try {
            switch (tipo) {
                case "GuiaTuristico" -> gestor.agregar(new GuiaTuristico(
                        new Rut(clave), campoA, new Direccion(campoB, campoC), e1, Integer.parseInt(e2)
                ));
                case "Proveedor" -> gestor.agregar(new Proveedor(
                        new Rut(clave), campoA, new Direccion(campoB, campoC), e1, Double.parseDouble(e2.replace(",", "."))
                ));
                case "Vehiculo" -> gestor.agregar(new Vehiculo(
                        clave, campoA, Integer.parseInt(e1), new Rut(e2)
                ));
                case "PaqueteTuristico" -> gestor.agregar(new PaqueteTuristico(
                        clave, campoA, campoB, Double.parseDouble(e1.replace(",", ".")), new Rut(e2)
                ));
                case "Reserva" -> gestor.agregar(new Reserva(
                        clave, new Rut(campoA), campoB, Integer.parseInt(e1), Double.parseDouble(e2.replace(",", "."))
                ));
                default -> gestor.agregar(new Cliente(
                        new Rut(clave), campoA, new Direccion(campoB, campoC), e1, e2
                ));
            }
            limpiar();
            refrescar(false);
        } catch (RutInvalidoException e) {
            JOptionPane.showMessageDialog(this, e.toString(), "RUT invalido", JOptionPane.ERROR_MESSAGE);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Valor numerico invalido.", "Formato", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void buscarEmergente() {
        String clave = JOptionPane.showInputDialog(this, "Ingrese RUT, patente, codigo de paquete o folio:", "Buscar", JOptionPane.QUESTION_MESSAGE);
        if (clave == null || clave.isBlank()) {
            return;
        }
        Registrable encontrado = gestor.buscar(clave);
        if (encontrado == null) {
            JOptionPane.showMessageDialog(this, "Sin resultados para: " + clave.trim(), "Busqueda", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        JOptionPane.showMessageDialog(this, encontrado.mostrarDatos(), "Resultado", JOptionPane.INFORMATION_MESSAGE);
    }

    private void limpiar() {
        txtClave.setText("");
        txtNombreOTitulo.setText("");
        txtCalleOHorario.setText("");
        txtComunaORef.setText("");
        txtExtra1.setText("");
        txtExtra2.setText("");
        txtClave.requestFocusInWindow();
    }

    private void refrescar(boolean incluirHistorial) {
        lblResumen.setText("Total: " + gestor.getRegistros().size()
                + " | Clientes: " + gestor.filtrarPorTipo(Cliente.class).size()
                + " | Guias: " + gestor.filtrarPorTipo(GuiaTuristico.class).size()
                + " | Proveedores: " + gestor.filtrarPorTipo(Proveedor.class).size()
                + " | Paquetes: " + gestor.filtrarPorTipo(PaqueteTuristico.class).size()
                + " | Reservas: " + gestor.filtrarPorTipo(Reserva.class).size());
        txtSalida.setText(gestor.generarReporte(incluirHistorial));
    }

    private void cargarInicial() {
        try {
            gestor.cargarDesdeTxt(ARCHIVO_DATOS);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Aviso al cargar .txt: " + e.getMessage());
        }
    }

    private void guardar(boolean confirmar) {
        try {
            gestor.guardarEnTxt(ARCHIVO_DATOS);
            refrescar(false);
            if (confirmar) {
                JOptionPane.showMessageDialog(this, "Guardado en " + ARCHIVO_DATOS);
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error al guardar: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }
}