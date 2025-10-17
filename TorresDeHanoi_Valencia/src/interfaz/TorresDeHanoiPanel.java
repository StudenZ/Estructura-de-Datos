package interfaz;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class TorresDeHanoiPanel extends JPanel {
    private Stack<Integer>[] torres;
    private List<Color> discoColores;
    private int movimientos;
    private boolean paused = false;

    public TorresDeHanoiPanel(int numDiscos) {
        torres = new Stack[3];
        discoColores = new ArrayList<>();
        movimientos = 0;

        for (int i = 0; i < 3; i++) {
            torres[i] = new Stack<>();
        }

        generarDiscos(numDiscos);

        setPreferredSize(new Dimension(700, 350));
        setBackground(new Color(250, 250, 255));
    }

    public void moverDisco(int origen, int destino) {
        int disco = torres[origen].pop();
        torres[destino].push(disco);
        movimientos++;
        repaint();
    }

    public synchronized void pausar() {
        paused = true;
    }

    public synchronized void reanudar() {
        paused = false;
        notify();
    }

    public synchronized void esperarSiPausado() {
        while (paused) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;
        GradientPaint gp = new GradientPaint(0, 0, new Color(230, 240, 255),
                                             0, getHeight(), new Color(180, 200, 255));
        g2.setPaint(gp);
        g2.fillRect(0, 0, getWidth(), getHeight());

        int torreWidth = getWidth() / 4;
        int torreHeight = getHeight() / 2;
        int discoHeight = 20;

        for (int i = 0; i < 3; i++) {
            int torreX = (i + 1) * torreWidth - torreWidth / 2;
            int torreY = getHeight() - torreHeight;
            g2.setColor(new Color(60, 60, 60));
            g2.fillRoundRect(torreX, torreY, 10, torreHeight, 10, 10);

            int discoY = getHeight() - discoHeight;
            for (int disco : torres[i]) {
                int discoWidth = disco * 25;
                int discoX = torreX - discoWidth / 2 + 5;
                g2.setColor(discoColores.get(disco - 1));
                g2.fillRoundRect(discoX, discoY, discoWidth, discoHeight, 10, 10);
                g2.setColor(Color.BLACK);
                g2.drawRoundRect(discoX, discoY, discoWidth, discoHeight, 10, 10);
                discoY -= discoHeight;
            }
        }

        g2.setColor(Color.DARK_GRAY);
        g2.setFont(new Font("SansSerif", Font.BOLD, 14));
        g2.drawString("Movimientos: " + movimientos, 10, 20);
    }

    public void reiniciar(int numDiscos) {
        movimientos = 0;
        for (int i = 0; i < 3; i++) {
            torres[i].clear();
        }
        discoColores.clear();
        generarDiscos(numDiscos);
        repaint();
    }

    private void generarDiscos(int numDiscos) {
        for (int i = numDiscos; i > 0; i--) {
            torres[0].push(i);
            discoColores.add(new Color((int) (Math.random() * 0x1000000)));
        }
    }
}
