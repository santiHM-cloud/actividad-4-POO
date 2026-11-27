package pruebaexcepciones;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class VentanaPruebaExcepciones extends JFrame implements ActionListener {
    private JTextArea pantalla;
    private JButton ejecutar;
    private JButton limpiar;

    public VentanaPruebaExcepciones() {
        inicio();
        setTitle("Prueba de excepciones");
        pack();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    private void inicio() {
        setLayout(new BorderLayout(0, 10));
        ((JPanel) getContentPane()).setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        add(new JLabel("¿Qué imprime el método main? Pulse Ejecutar:"), BorderLayout.NORTH);

        pantalla = new JTextArea(9, 34);
        pantalla.setEditable(false);
        pantalla.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        JScrollPane scroll = new JScrollPane(pantalla);
        scroll.setBorder(BorderFactory.createTitledBorder("Pantalla"));
        add(scroll, BorderLayout.CENTER);

        ejecutar = new JButton("Ejecutar");
        ejecutar.addActionListener(this);
        limpiar = new JButton("Limpiar");
        limpiar.addActionListener(this);
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 4));
        botones.add(ejecutar);
        botones.add(limpiar);
        add(botones, BorderLayout.SOUTH);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == ejecutar) {
            pantalla.setText("");
            for (String linea : PruebaExcepciones.ejecutar()) {
                pantalla.append(linea + "\n");
            }
        }
        if (evento.getSource() == limpiar) {
            pantalla.setText("");
        }
    }
}
