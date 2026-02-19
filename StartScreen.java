import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.plaf.basic.BasicButtonUI;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

/**
 * Classe que representa a tela inicial do jogo.
 *
 * @author SUELLEN FERRAZ-90981
 * @version 1.0 (08/05/2025)
 */
public class StartScreen extends JFrame {
    /** Imagem que será exibida como fundo da tela inicial */
    private BufferedImage backgroundImage;

    /**
     * Construtor que configura a tela inicial com seus componentes visuais
     */
    public StartScreen() {
        setTitle("PERCEBES & ESCAPES - Projeto POO");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);
        setResizable(false);

        try {
            backgroundImage = ImageIO.read(new File("assets/logo.png"));
        } catch (IOException e) {
            System.err.println("Erro ao carregar imagem de fundo: " + e.getMessage());
        }

        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (backgroundImage != null) {
                    g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
                }
            }
        };
        mainPanel.setLayout(null);

        JButton startButton = new JButton("Iniciar Jogo");
        startButton.setFont(new Font("Arial", Font.BOLD, 24));
        startButton.setBounds(430, 200, 200, 60);
        startButton.setBackground(new Color(47, 45, 42));
        startButton.setForeground(new Color(216, 155, 53));
        startButton.setFocusPainted(false);
        startButton.setBorderPainted(false);
        startButton.setContentAreaFilled(false);
        startButton.setOpaque(false);

        startButton.setUI(new BasicButtonUI() {
            @Override
            public void paint(Graphics g, JComponent c) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                AbstractButton b = (AbstractButton) c;
                ButtonModel model = b.getModel();

                RoundRectangle2D.Float shape = new RoundRectangle2D.Float(0, 0, c.getWidth()-1, c.getHeight()-1, 30, 30);
                g2.setColor(startButton.getBackground());
                g2.fill(shape);

                if (model.isRollover()) {
                    g2.setColor(new Color(77, 75, 72));
                    g2.fill(shape);
                }

                g2.setColor(new Color(216, 155, 53));
                g2.setStroke(new BasicStroke(2));
                g2.draw(shape);

                super.paint(g2, c);
                g2.dispose();
            }
        });

        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                Cliente.iniciarJogo();
            }
        });

        mainPanel.add(startButton);
        setContentPane(mainPanel);
        setVisible(true);
    }
}