package vista;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.Font;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 * Ventana del sistema. ENTREGADA POR EL DOCENTE: no necesita modificarla.
 * Solo captura datos (getters) y muestra resultados (mostrar).
 */
public class VentanaMotoTaller extends JFrame {

    private JTextField txtCodigo;
    private JTextField txtNombre;
    private JComboBox<String> cmbEspecialidad;
    private JComboBox<String> cmbNivel;
    private JTextField txtMaxOrdenes;
    private JButton btnRegistrarMecanico;
    private JButton btnVerEstado;
    private JTextField txtPlaca;
    private JTextField txtCliente;
    private JTextField txtCilindraje;
    private JComboBox<String> cmbEspOrden;
    private JButton btnRegistrarOrden;
    private JTextField txtCodigoIncapacidad;
    private JButton btnIncapacitar;
    private JTextArea areaResultados;

    public VentanaMotoTaller() {
        setTitle("MOTOTALLER - Ordenes de servicio (Examen B)");
        setSize(980, 640);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        txtCodigo = new JTextField();
        txtCodigo.setName("txtCodigo");
        txtNombre = new JTextField();
        txtNombre.setName("txtNombre");
        cmbEspecialidad = new JComboBox<>(new String[]{"MOTOR", "FRENOS", "ELECTRICO"});
        cmbEspecialidad.setName("cmbEspecialidad");
        cmbNivel = new JComboBox<>(new String[]{"JUNIOR", "SENIOR"});
        cmbNivel.setName("cmbNivel");
        txtMaxOrdenes = new JTextField();
        txtMaxOrdenes.setName("txtMaxOrdenes");
        btnRegistrarMecanico = new JButton("Registrar mecanico");
        btnRegistrarMecanico.setActionCommand("REGISTRAR_MECANICO");
        btnVerEstado = new JButton("Ver estado");
        btnVerEstado.setActionCommand("VER_ESTADO");
        txtPlaca = new JTextField();
        txtPlaca.setName("txtPlaca");
        txtCliente = new JTextField();
        txtCliente.setName("txtCliente");
        txtCilindraje = new JTextField();
        txtCilindraje.setName("txtCilindraje");
        cmbEspOrden = new JComboBox<>(new String[]{"MOTOR", "FRENOS", "ELECTRICO"});
        cmbEspOrden.setName("cmbEspOrden");
        btnRegistrarOrden = new JButton("Registrar orden");
        btnRegistrarOrden.setActionCommand("REGISTRAR_ORDEN");
        txtCodigoIncapacidad = new JTextField();
        txtCodigoIncapacidad.setName("txtCodigoIncapacidad");
        btnIncapacitar = new JButton("Registrar incapacidad");
        btnIncapacitar.setActionCommand("INCAPACITAR");
        areaResultados = new JTextArea();
        areaResultados.setEditable(false);
        areaResultados.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));

        JPanel columna = new JPanel();
        columna.setLayout(new BoxLayout(columna, BoxLayout.Y_AXIS));
        JPanel p1 = new JPanel(new GridLayout(6, 2, 5, 5));
        p1.setBorder(BorderFactory.createTitledBorder("RF1. Mecanicos"));
        p1.add(new JLabel("Codigo:"));
        p1.add(txtCodigo);
        p1.add(new JLabel("Nombre:"));
        p1.add(txtNombre);
        p1.add(new JLabel("Especialidad:"));
        p1.add(cmbEspecialidad);
        p1.add(new JLabel("Nivel:"));
        p1.add(cmbNivel);
        p1.add(new JLabel("Maximo de ordenes:"));
        p1.add(txtMaxOrdenes);
        p1.add(btnRegistrarMecanico);
        p1.add(btnVerEstado);
        columna.add(p1);
        JPanel p2 = new JPanel(new GridLayout(5, 2, 5, 5));
        p2.setBorder(BorderFactory.createTitledBorder("RF2. Registrar orden"));
        p2.add(new JLabel("Placa:"));
        p2.add(txtPlaca);
        p2.add(new JLabel("Cliente:"));
        p2.add(txtCliente);
        p2.add(new JLabel("Cilindraje (cc):"));
        p2.add(txtCilindraje);
        p2.add(new JLabel("Especialidad:"));
        p2.add(cmbEspOrden);
        p2.add(new JLabel(""));
        p2.add(btnRegistrarOrden);
        columna.add(p2);
        JPanel p3 = new JPanel(new GridLayout(2, 2, 5, 5));
        p3.setBorder(BorderFactory.createTitledBorder("RF3. Incapacidad de mecanico"));
        p3.add(new JLabel("Codigo mecanico:"));
        p3.add(txtCodigoIncapacidad);
        p3.add(new JLabel(""));
        p3.add(btnIncapacitar);
        columna.add(p3);

        JPanel izquierda = new JPanel(new BorderLayout());
        izquierda.add(columna, BorderLayout.NORTH);

        JScrollPane scroll = new JScrollPane(areaResultados);
        scroll.setBorder(BorderFactory.createTitledBorder("Resultados"));

        setLayout(new BorderLayout(8, 8));
        add(izquierda, BorderLayout.WEST);
        add(scroll, BorderLayout.CENTER);
    }

    public void agregarOyente(ActionListener oyente) {
        btnRegistrarMecanico.addActionListener(oyente);
        btnVerEstado.addActionListener(oyente);
        btnRegistrarOrden.addActionListener(oyente);
        btnIncapacitar.addActionListener(oyente);
    }

    public String getCodigo() {
        return txtCodigo.getText().trim();
    }
    public String getNombre() {
        return txtNombre.getText().trim();
    }
    public String getEspecialidad() {
        return (String) cmbEspecialidad.getSelectedItem();
    }
    public String getNivel() {
        return (String) cmbNivel.getSelectedItem();
    }
    public String getMaxOrdenes() {
        return txtMaxOrdenes.getText().trim();
    }
    public String getPlaca() {
        return txtPlaca.getText().trim();
    }
    public String getCliente() {
        return txtCliente.getText().trim();
    }
    public String getCilindraje() {
        return txtCilindraje.getText().trim();
    }
    public String getEspOrden() {
        return (String) cmbEspOrden.getSelectedItem();
    }
    public String getCodigoIncapacidad() {
        return txtCodigoIncapacidad.getText().trim();
    }

    public void mostrar(String texto) {
        areaResultados.append(texto + "\n\n");
        areaResultados.setCaretPosition(areaResultados.getDocument().getLength());
    }
}
