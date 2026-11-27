package archivos;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class VentanaLeerArchivo extends JFrame implements ActionListener {
    private JTextField campoRuta;
    private JButton examinar;
    private JButton leer;
    private JButton limpiar;
    private JTextArea contenido;
    private JLabel estado;

    public VentanaLeerArchivo() {
        inicio();
        setTitle("Lectura de archivos");
        pack();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    private void inicio() {
        setLayout(new BorderLayout(0, 10));
        ((JPanel) getContentPane()).setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        campoRuta = new JTextField("prueba.txt", 26);
        examinar = new JButton("Examinar...");
        examinar.addActionListener(this);
        JPanel panelRuta = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        panelRuta.setBorder(BorderFactory.createTitledBorder("Archivo de texto"));
        panelRuta.add(campoRuta);
        panelRuta.add(examinar);

        leer = new JButton("Leer archivo");
        leer.addActionListener(this);
        limpiar = new JButton("Limpiar");
        limpiar.addActionListener(this);
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 4));
        botones.add(leer);
        botones.add(limpiar);

        JPanel superior = new JPanel(new BorderLayout(0, 4));
        superior.add(panelRuta, BorderLayout.CENTER);
        superior.add(botones, BorderLayout.SOUTH);

        contenido = new JTextArea(10, 40);
        contenido.setEditable(false);
        contenido.setLineWrap(true);
        contenido.setWrapStyleWord(true);
        contenido.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        JScrollPane scroll = new JScrollPane(contenido);
        scroll.setBorder(BorderFactory.createTitledBorder("Contenido del archivo"));

        estado = new JLabel(" ");
        add(superior, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(estado, BorderLayout.SOUTH);
    }

    private void alertar(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "No se pudo leer", JOptionPane.ERROR_MESSAGE);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == examinar) {
            JFileChooser selector = new JFileChooser(new File("."));
            if (selector.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                campoRuta.setText(selector.getSelectedFile().getPath());
            }
        }
        if (evento.getSource() == leer) {
            String ruta = campoRuta.getText().trim();
            contenido.setText("");
            estado.setText(" ");
            if (ruta.isEmpty()) {
                alertar("Escriba o seleccione la ruta del archivo.");
                return;
            }
            try {
                String texto = LeerArchivo.leer(ruta);
                contenido.setText(texto);
                contenido.setCaretPosition(0);
                int lineas = texto.isEmpty() ? 0 : texto.split("\n", -1).length - 1;
                estado.setText("Archivo leído correctamente: " + lineas + " líneas.");
            } catch (FileNotFoundException e) {
                alertar("No se encontró el archivo: " + ruta);
            } catch (IOException e) {
                alertar("Ocurrió un error al leer el archivo: " + e.getMessage());
            }
        }
        if (evento.getSource() == limpiar) {
            contenido.setText("");
            estado.setText(" ");
        }
    }
}
