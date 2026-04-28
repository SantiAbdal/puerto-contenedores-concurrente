package ui;

import javax.swing.*;
import javax.swing.text.DefaultCaret;
import java.awt.*;

public class PuertoUI extends JFrame {

    // Panel muelle
    private final JLabel[] lugaresLabel;
    private final int capacidadMuelle;

    // Panel almacen
    private final JProgressBar barraAlmacen;
    private final JLabel ocupacionLabel;

    // Panel actores
    private final DefaultListModel<String> modeloBarcos;
    private final DefaultListModel<String> modeloGruas;
    private final DefaultListModel<String> modeloCamiones;

    // Panel log
    private final JTextArea logArea;

    public PuertoUI(int capacidadMuelle, int capacidadAlmacen, int cantidadGruas, int cantidadCamiones) {
        this.capacidadMuelle = capacidadMuelle;
        this.lugaresLabel = new JLabel[capacidadMuelle];

        setTitle("Simulación Puerto de Contenedores");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        setSize(900, 600);

        // Panel izquierdo
        JPanel panelIzquierdo = new JPanel();
        panelIzquierdo.setLayout(new BoxLayout(panelIzquierdo, BoxLayout.Y_AXIS));
        panelIzquierdo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 5));
        panelIzquierdo.setPreferredSize(new Dimension(400, 600));

        // Muelle
        JPanel panelMuelle = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelMuelle.setBorder(BorderFactory.createTitledBorder("Muelle"));
        for (int i = 0; i < capacidadMuelle; i++) {
            lugaresLabel[i] = new JLabel("[ LIBRE ]");
            lugaresLabel[i].setForeground(Color.GREEN.darker());
            lugaresLabel[i].setFont(new Font("Monospaced", Font.BOLD, 13));
            panelMuelle.add(lugaresLabel[i]);
        }
        panelIzquierdo.add(panelMuelle);

        // Almacen
        JPanel panelAlmacen = new JPanel(new BorderLayout(5, 5));
        panelAlmacen.setBorder(BorderFactory.createTitledBorder("Almacén (0/" + capacidadAlmacen + ")"));
        barraAlmacen = new JProgressBar(0, capacidadAlmacen);
        barraAlmacen.setStringPainted(true);
        barraAlmacen.setString("0 / " + capacidadAlmacen);
        ocupacionLabel = new JLabel("Vacío", SwingConstants.CENTER);
        panelAlmacen.add(barraAlmacen, BorderLayout.CENTER);
        panelAlmacen.add(ocupacionLabel, BorderLayout.SOUTH);
        panelIzquierdo.add(panelAlmacen);

        // Barcos
        modeloBarcos = new DefaultListModel<>();
        JList<String> listaBarcos = new JList<>(modeloBarcos);
        JScrollPane scrollBarcos = new JScrollPane(listaBarcos);
        scrollBarcos.setBorder(BorderFactory.createTitledBorder("Barcos"));
        scrollBarcos.setPreferredSize(new Dimension(380, 120));
        panelIzquierdo.add(scrollBarcos);

        // Gruas y camiones
        JPanel panelActores = new JPanel(new GridLayout(1, 2, 5, 0));
        modeloGruas = new DefaultListModel<>();
        for (int i = 1; i <= cantidadGruas; i++) modeloGruas.addElement("Grúa " + i + " — DISPONIBLE");
        JList<String> listaGruas = new JList<>(modeloGruas);
        JScrollPane scrollGruas = new JScrollPane(listaGruas);
        scrollGruas.setBorder(BorderFactory.createTitledBorder("Grúas"));

        modeloCamiones = new DefaultListModel<>();
        for (int i = 1; i <= cantidadCamiones; i++) modeloCamiones.addElement("Camión C" + i + " — ESPERANDO");
        JList<String> listaCamiones = new JList<>(modeloCamiones);
        JScrollPane scrollCamiones = new JScrollPane(listaCamiones);
        scrollCamiones.setBorder(BorderFactory.createTitledBorder("Camiones"));

        panelActores.add(scrollGruas);
        panelActores.add(scrollCamiones);
        panelIzquierdo.add(panelActores);

        // Panel derecho — log
        logArea = new JTextArea();
        logArea.setEditable(false);
        logArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        DefaultCaret caret = (DefaultCaret) logArea.getCaret();
        caret.setUpdatePolicy(DefaultCaret.ALWAYS_UPDATE);
        JScrollPane scrollLog = new JScrollPane(logArea);
        scrollLog.setBorder(BorderFactory.createTitledBorder("Log"));

        add(panelIzquierdo, BorderLayout.WEST);
        add(scrollLog, BorderLayout.CENTER);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    // --- Métodos de actualización ---

    public void log(String mensaje) {
        SwingUtilities.invokeLater(() -> logArea.append(mensaje + "\n"));
    }

    public void ocuparLugarMuelle(String nombreBarco) {
        SwingUtilities.invokeLater(() -> {
            for (int i = 0; i < lugaresLabel.length; i++) {
                if (lugaresLabel[i].getText().equals("[ LIBRE ]")) {
                    lugaresLabel[i].setText("[" + nombreBarco + "]");
                    lugaresLabel[i].setForeground(Color.RED.darker());
                    break;
                }
            }
        });
    }

    public void liberarLugarMuelle(String nombreBarco) {
        SwingUtilities.invokeLater(() -> {
            for (JLabel label : lugaresLabel) {
                if (label.getText().equals("[" + nombreBarco + "]")) {
                    label.setText("[ LIBRE ]");
                    label.setForeground(Color.GREEN.darker());
                    break;
                }
            }
        });
    }

    public void actualizarAlmacen(int ocupacion, int capacidad) {
        SwingUtilities.invokeLater(() -> {
            barraAlmacen.setValue(ocupacion);
            barraAlmacen.setString(ocupacion + " / " + capacidad);
            if (ocupacion == 0) ocupacionLabel.setText("Vacío");
            else if (ocupacion == capacidad) ocupacionLabel.setText("¡Almacén lleno!");
            else ocupacionLabel.setText("Ocupación: " + ocupacion + "/" + capacidad);
        });
    }

    public void actualizarBarco(String nombreBarco, String estado) {
        SwingUtilities.invokeLater(() -> {
            for (int i = 0; i < modeloBarcos.size(); i++) {
                if (modeloBarcos.get(i).startsWith(nombreBarco)) {
                    modeloBarcos.set(i, nombreBarco + " — " + estado);
                    return;
                }
            }
            modeloBarcos.addElement(nombreBarco + " — " + estado);
        });
    }

    public void actualizarGrua(int indice, String estado) {
        SwingUtilities.invokeLater(() -> modeloGruas.set(indice, "Grúa " + (indice + 1) + " — " + estado));
    }

    public void actualizarCamion(String id, String estado) {
        SwingUtilities.invokeLater(() -> {
            for (int i = 0; i < modeloCamiones.size(); i++) {
                if (modeloCamiones.get(i).startsWith("Camión " + id)) {
                    modeloCamiones.set(i, "Camión " + id + " — " + estado);
                    return;
                }
            }
        });
    }
}