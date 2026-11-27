package equipo;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class VentanaEquipo extends JFrame implements ActionListener {
    private JTextField campoEquipo;
    private JTextField campoUniversidad;
    private JTextField campoLenguaje;
    private JTextField campoNombre;
    private JTextField campoApellidos;
    private JButton crearEquipo;
    private JButton anadir;
    private JTextArea resumen;
    private EquipoMaratonProgramacion equipo;

    public VentanaEquipo() {
        inicio();
        setTitle("Equipo de maratón de programación");
        pack();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    private void inicio() {
        setLayout(new BorderLayout(0, 10));
        ((JPanel) getContentPane()).setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        campoEquipo = new JTextField(26);
        campoUniversidad = new JTextField(26);
        campoLenguaje = new JTextField(26);
        JPanel panelEquipo = new JPanel(new GridLayout(3, 2, 8, 8));
        panelEquipo.setBorder(BorderFactory.createTitledBorder("1. Datos del equipo"));
        panelEquipo.add(new JLabel("Nombre del equipo:"));
        panelEquipo.add(campoEquipo);
        panelEquipo.add(new JLabel("Universidad:"));
        panelEquipo.add(campoUniversidad);
        panelEquipo.add(new JLabel("Lenguaje:"));
        panelEquipo.add(campoLenguaje);
        crearEquipo = new JButton("Crear equipo");
        crearEquipo.addActionListener(this);
        JPanel botonEquipo = new JPanel(new FlowLayout(FlowLayout.CENTER));
        botonEquipo.add(crearEquipo);
        JPanel bloqueEquipo = new JPanel(new BorderLayout(0, 4));
        bloqueEquipo.add(panelEquipo, BorderLayout.CENTER);
        bloqueEquipo.add(botonEquipo, BorderLayout.SOUTH);

        campoNombre = new JTextField(26);
        campoApellidos = new JTextField(26);
        JPanel panelProg = new JPanel(new GridLayout(2, 2, 8, 8));
        panelProg.setBorder(BorderFactory.createTitledBorder("2. Programador (mínimo 2, máximo 3)"));
        panelProg.add(new JLabel("Nombre:"));
        panelProg.add(campoNombre);
        panelProg.add(new JLabel("Apellidos:"));
        panelProg.add(campoApellidos);
        anadir = new JButton("Añadir programador");
        anadir.addActionListener(this);
        JPanel botonProg = new JPanel(new FlowLayout(FlowLayout.CENTER));
        botonProg.add(anadir);
        JPanel bloqueProg = new JPanel(new BorderLayout(0, 4));
        bloqueProg.add(panelProg, BorderLayout.CENTER);
        bloqueProg.add(botonProg, BorderLayout.SOUTH);

        JPanel formularios = new JPanel(new BorderLayout(0, 6));
        formularios.add(bloqueEquipo, BorderLayout.NORTH);
        formularios.add(bloqueProg, BorderLayout.CENTER);

        resumen = new JTextArea(9, 32);
        resumen.setEditable(false);
        resumen.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        JPanel panelResumen = new JPanel(new BorderLayout());
        panelResumen.setBorder(BorderFactory.createTitledBorder("Estado del equipo"));
        panelResumen.add(resumen, BorderLayout.CENTER);

        add(formularios, BorderLayout.CENTER);
        add(panelResumen, BorderLayout.SOUTH);
    }

    private void alertar(String mensaje, String titulo) {
        JOptionPane.showMessageDialog(this, mensaje, titulo, JOptionPane.WARNING_MESSAGE);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == crearEquipo) {
            try {
                EquipoMaratonProgramacion.validarObligatorio(campoEquipo.getText(), "nombre del equipo");
                EquipoMaratonProgramacion.validarObligatorio(campoUniversidad.getText(), "universidad");
                EquipoMaratonProgramacion.validarObligatorio(campoLenguaje.getText(), "lenguaje");
                equipo = new EquipoMaratonProgramacion(campoEquipo.getText().trim(),
                        campoUniversidad.getText().trim(), campoLenguaje.getText().trim());
                resumen.setText(equipo.resumen());
            } catch (IllegalArgumentException e) {
                alertar(e.getMessage(), "Dato inválido");
            }
        }
        if (evento.getSource() == anadir) {
            if (equipo == null) {
                alertar("Primero debe crear el equipo.", "Falta el equipo");
                return;
            }
            try {
                EquipoMaratonProgramacion.validarCampo(campoNombre.getText(), "nombre");
                EquipoMaratonProgramacion.validarCampo(campoApellidos.getText(), "apellidos");
                equipo.anadir(new Programador(campoNombre.getText().trim(), campoApellidos.getText().trim()));
                resumen.setText(equipo.resumen());
                campoNombre.setText("");
                campoApellidos.setText("");
                campoNombre.requestFocus();
            } catch (IllegalStateException e) {
                alertar(e.getMessage(), "Equipo completo");
            } catch (IllegalArgumentException e) {
                alertar(e.getMessage(), "Dato inválido");
            }
        }
    }
}
