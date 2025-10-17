package ejecutable;

import java.awt.*;
import javax.swing.*;

import interfaz.TorresDeHanoiPanel;
import logicarecursividad.TorresDeHanoi;

public class TorresDeHanoiApp {
    public static void main(String[] args) {
        TorresDeHanoiPanel panel = new TorresDeHanoiPanel(3);
        TorresDeHanoi hanoi = new TorresDeHanoi(panel);

        JFrame frame = new JFrame("Torres de Hanoi - Simulación Visual");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        controlPanel.setBackground(new Color(220, 230, 250));

        JLabel titulo = new JLabel("Simulador de Torres de Hanoi");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 18));
        titulo.setForeground(new Color(30, 50, 120));

        JLabel label = new JLabel("Discos:");
        JTextField numDiscosField = new JTextField("3", 4);
        JButton startButton = new JButton("Iniciar");
        JButton pauseButton = new JButton("Pausar");
        JButton resumeButton = new JButton("Reanudar");
        JButton resetButton = new JButton("Reiniciar");

        JLabel velocidadLabel = new JLabel("Velocidad:");
        JSlider velocidadSlider = new JSlider(1, 10, 5);
        velocidadSlider.setPreferredSize(new Dimension(100, 20));
        velocidadSlider.setPaintTicks(true);
        velocidadSlider.setPaintLabels(true);

        controlPanel.add(titulo);
        controlPanel.add(label);
        controlPanel.add(numDiscosField);
        controlPanel.add(startButton);
        controlPanel.add(pauseButton);
        controlPanel.add(resumeButton);
        controlPanel.add(resetButton);
        controlPanel.add(velocidadLabel);
        controlPanel.add(velocidadSlider);
        
        startButton.addActionListener(e -> {
            try {
                int numDiscos = Integer.parseInt(numDiscosField.getText());
                panel.reiniciar(numDiscos);
                int delay = 1000 / velocidadSlider.getValue();

                new Thread(() -> hanoi.resolver(numDiscos, 0, 1, 2, delay)).start();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Ingrese un número válido.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        pauseButton.addActionListener(e -> panel.pausar());
        resumeButton.addActionListener(e -> panel.reanudar());

        resetButton.addActionListener(e -> {
            int numDiscos = Integer.parseInt(numDiscosField.getText());
            panel.reiniciar(numDiscos);
        });

        frame.add(controlPanel, BorderLayout.NORTH);
        frame.add(panel, BorderLayout.CENTER);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
