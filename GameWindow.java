import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe responsável por criar e gerenciar a janela principal do jogo.
 * Estende JPanel para fornecer uma área de desenho personalizada.
 *
 * @author SUELLEN FERRAZ-90981, LUIS MOREIRA-81432, RODRIGO DAMÁSIO-85500
 * @version 1.0 (08/05/2025)
 */
public class GameWindow extends JPanel {
    /** Lista de objetos do jogo a serem renderizados */
    private List<IGameObject> gameObjects;
    /** Imagem de fundo do jogo */
    private BufferedImage backgroundImage;

    /**
     * Construtor que inicializa a janela do jogo.
     * Configura a janela principal, carrega recursos e define listeners de eventos.
     *
     * @param gameObjects Lista de objetos do jogo a serem renderizados
     * @param engine Referência ao motor do jogo para processamento de entrada
     * @throws IOException Se houver erro ao carregar recursos gráficos
     */
    public GameWindow(List<IGameObject> gameObjects, GameEngine engine) throws IOException {
        this.gameObjects = gameObjects;
        backgroundImage = ImageIO.read(new File("assets/fundo.jpg"));

        JFrame frame = new JFrame("PERCEBES & ESCAPES - Projeto POO");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(this);
        frame.setSize(800, 600);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        frame.setResizable(false);
        this.setFocusable(true);
        this.requestFocusInWindow();

        ImageIcon icon = new ImageIcon("assets/percebe.png");
        Image image = icon.getImage();
        frame.setIconImage(image);
        setSize(500, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);

        this.addKeyListener(new KeyAdapter() {
            /**
             * Processa eventos de tecla pressionada.
             * @param e Evento de tecla
             */
            @Override
            public void keyPressed(KeyEvent e) {
                engine.userInput(e);
            }
        });
    }

    public void setGameObjects(List<IGameObject> list) {
        this.gameObjects = new ArrayList<>(list);
    }

    /**
     * Sobrescreve o método de desenho do componente.
     * Responsável por renderizar todos os objetos do jogo na tela.
     *
     * @param g Contexto gráfico para desenho
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (IGameObject obj : this.gameObjects) {
            obj.shape().update(obj.transform());
            obj.shape().draw(g);
        }
    }
}