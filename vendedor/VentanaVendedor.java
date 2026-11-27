package vendedor;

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

public class VentanaVendedor extends JFrame implements ActionListener {
    private JTextField campoNombre;
    private JTextField campoApellidos;
    private JTextField campoEdad;
    private JButton crear;
    private JButton limpiar;
    private JTextArea datos;

    public VentanaVendedor() {
        inicio();
        setTitle("Vendedor");
        pack();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    private void inicio() {
        setLayout(new BorderLayout(0, 10));
        ((JPanel) getContentPane()).setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        campoNombre = new JTextField(16);
        campoApellidos = new JTextField(16);
        campoEdad = new JTextField(16);
        JPanel formulario = new JPanel(new GridLayout(3, 2, 8, 8));
        formulario.setBorder(BorderFactory.createTitledBorder("Datos del vendedor"));
        formulario.add(new JLabel("Nombre:"));
        formulario.add(campoNombre);
        formulario.add(new JLabel("Apellidos:"));
        formulario.add(campoApellidos);
        formulario.add(new JLabel("Edad:"));
        formulario.add(campoEdad);

        crear = new JButton("Crear vendedor");
        crear.addActionListener(this);
        limpiar = new JButton("Limpiar");
        limpiar.addActionListener(this);
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 4));
        botones.add(crear);
        botones.add(limpiar);

        datos = new JTextArea(3, 24);
        datos.setEditable(false);
        datos.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        JPanel resultado = new JPanel(new BorderLayout());
        resultado.setBorder(BorderFactory.createTitledBorder("Vendedor creado"));
        resultado.add(datos, BorderLayout.CENTER);

        JPanel superior = new JPanel(new BorderLayout(0, 4));
        superior.add(formulario, BorderLayout.CENTER);
        superior.add(botones, BorderLayout.SOUTH);
        add(superior, BorderLayout.CENTER);
        add(resultado, BorderLayout.SOUTH);
    }

    private void alertar(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Dato inválido", JOptionPane.WARNING_MESSAGE);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == crear) {
            String nombre = campoNombre.getText().trim();
            String apellidos = campoApellidos.getText().trim();
            String textoEdad = campoEdad.getText().trim();
            datos.setText("");
            if (nombre.isEmpty() || apellidos.isEmpty() || textoEdad.isEmpty()) {
                alertar("Todos los campos son obligatorios.");
                return;
            }
            try {
                int edad = Integer.parseInt(textoEdad);
                Vendedor vendedor = new Vendedor(nombre, apellidos);
                vendedor.verificarEdad(edad);
                datos.setText(vendedor.obtenerDatos());
            } catch (NumberFormatException e) {
                alertar("La edad debe ser un número entero.");
            } catch (IllegalArgumentException e) {
                alertar(e.getMessage());
            }
        }
        if (evento.getSource() == limpiar) {
            campoNombre.setText("");
            campoApellidos.setText("");
            campoEdad.setText("");
            datos.setText("");
            campoNombre.requestFocus();
        }
    }
}
