package calculos;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class VentanaCalculos extends JFrame implements ActionListener {
    private JTextField campoValor;
    private JButton logaritmo;
    private JButton raiz;
    private JButton limpiar;
    private JLabel resultado;
    private JLabel estado;

    public VentanaCalculos() {
        inicio();
        setTitle("Cálculos numéricos");
        pack();
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    private void inicio() {
        setLayout(new BorderLayout(0, 10));
        ((JPanel) getContentPane()).setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        campoValor = new JTextField(12);
        JPanel entrada = new JPanel(new GridLayout(1, 2, 8, 8));
        entrada.setBorder(BorderFactory.createTitledBorder("Valor"));
        entrada.add(new JLabel("Valor numérico:"));
        entrada.add(campoValor);

        logaritmo = new JButton("Logaritmo neperiano");
        raiz = new JButton("Raíz cuadrada");
        limpiar = new JButton("Limpiar");
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 4));
        for (JButton boton : new JButton[] {logaritmo, raiz, limpiar}) {
            boton.addActionListener(this);
            botones.add(boton);
        }

        resultado = new JLabel("Resultado = ");
        estado = new JLabel(" ");
        JPanel salida = new JPanel(new GridLayout(2, 1, 0, 4));
        salida.setBorder(BorderFactory.createTitledBorder("Resultado"));
        salida.add(resultado);
        salida.add(estado);

        JPanel superior = new JPanel(new BorderLayout(0, 4));
        superior.add(entrada, BorderLayout.CENTER);
        superior.add(botones, BorderLayout.SOUTH);
        add(superior, BorderLayout.CENTER);
        add(salida, BorderLayout.SOUTH);
    }

    private void alertar(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Dato inválido", JOptionPane.WARNING_MESSAGE);
    }

    private void calcular(boolean esLogaritmo) {
        try {
            double valor = Double.parseDouble(campoValor.getText().trim().replace(',', '.'));
            if (Double.isNaN(valor) || Double.isInfinite(valor)) {
                throw new NumberFormatException();
            }
            double r = esLogaritmo
                    ? CalculosNumericos.calcularLogaritmoNeperiano(valor)
                    : CalculosNumericos.calcularRaizCuadrada(valor);
            resultado.setText((esLogaritmo ? "Logaritmo neperiano = " : "Raíz cuadrada = ")
                    + String.format("%.4f", r));
        } catch (ArithmeticException e) {
            resultado.setText("Resultado = ");
            alertar(e.getMessage());
        } catch (NumberFormatException e) {
            resultado.setText("Resultado = ");
            alertar("El valor debe ser numérico.");
        } catch (Exception e) {
            resultado.setText("Resultado = ");
            alertar("Ocurrió un error inesperado: " + e.getMessage());
        } finally {
            estado.setText("Última operación: " + (esLogaritmo ? "logaritmo neperiano" : "raíz cuadrada"));
        }
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == logaritmo) {
            calcular(true);
        }
        if (evento.getSource() == raiz) {
            calcular(false);
        }
        if (evento.getSource() == limpiar) {
            campoValor.setText("");
            resultado.setText("Resultado = ");
            estado.setText(" ");
            campoValor.requestFocus();
        }
    }
}
