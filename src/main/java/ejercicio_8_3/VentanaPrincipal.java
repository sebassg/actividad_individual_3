package ejercicio_8_3;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class VentanaPrincipal extends JFrame implements ActionListener {

    private Container contenedor;
    private JButton cilindro, esfera, piramide;

    public VentanaPrincipal() {
        inicio();
        setTitle("Figuras");
        setSize(350, 160);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private void inicio() {
        contenedor = getContentPane();
        contenedor.setLayout(null);

        cilindro = new JButton("Cilindro");
        cilindro.setBounds(20, 50, 90, 30);
        cilindro.addActionListener(this);

        esfera = new JButton("Esfera");
        esfera.setBounds(125, 50, 90, 30);
        esfera.addActionListener(this);

        piramide = new JButton("Piramide");
        piramide.setBounds(230, 50, 100, 30);
        piramide.addActionListener(this);

        contenedor.add(cilindro);
        contenedor.add(esfera);
        contenedor.add(piramide);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == esfera) {
            new VentanaEsfera().setVisible(true);
        }
        if (evento.getSource() == cilindro) {
            new VentanaCilindro().setVisible(true);
        }
        if (evento.getSource() == piramide) {
            new VentanaPiramide().setVisible(true);
        }
    }
}
