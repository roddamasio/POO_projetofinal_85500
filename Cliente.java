import java.awt.*;
import java.io.IOException;
import java.util.ArrayList;
import javax.swing.SwingUtilities;

/**
 * Classe principal que inicializa e controla o jogo Percebes & Escapes                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 .
 * Responsável por criar a interface gráfica e gerenciar os objetos do jogo.
 * @author SUELLEN FERRAZ-90981, LUIS MOREIRA-81432, RODRIGO DAMÁSIO-85500
 * @version 1.0 (08/05/2025)
 */

public class Cliente {

    static GameEngine engine;
    static GameObject gaOVER;

    /**
     * Método principal que inicia a aplicação.
     * Utiliza SwingUtilities para garantir que a interface gráfica seja criada na thread de eventos.
     * @param args argumentos da linha de comando (não utilizados)/
      */

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new StartScreen();
        });
    }

    /**
     * Inicializa todos os componentes do jogo.
     * Cria os objetos do jogo como corações de vida, fundo, placar e demais elementos.
     * Configura o motor do jogo e inicia a janela principal.
     * @throws IOException caso ocorra erro ao carregar recursos (imagens)
     */

    public static void iniciarJogo() {
        try {
            IShape pescadorShape = new ShapeImg("assets/pescador.png", 60, 100);
            IBehaviour pescadorBehaviour = new PescadorBehaviour();
            IGameObject pescador = new GameObject(
                    "Pescador",
                    "50 360 0 0 1",
                    "0 0 25",
                    "0 0 0 0 0",
                    pescadorShape,
                    pescadorBehaviour
            );

            IShape heartShape = new ShapeImg("assets/coracao3.png", 140, 38);
            IBehaviour heartBeh = new LifeBehaviour();
            IGameObject heart = new GameObject(
                    "Hearts",
                    "640 55 0 0 0",
                    "0 0 0 1 1 0 1 1",
                    "0 0 0 0 0",
                    heartShape,
                    heartBeh
            );


            IShape shapeImg = new ShapeImg("assets/fundo.jpg", 800, 600);
            Behaviour backgroundBehaviour = new StaticBehaviour();
            GameObject background = new GameObject(
                    "Background",
                    "0 -33 0 0 0",
                    "0 0 0 1 1 0 1 1",
                    "0 0 0 0 0",
                    shapeImg,
                    backgroundBehaviour
            );

            IShape texte = new ShapeText("0", new Font("Consolas", Font.BOLD, 32), Color.WHITE, new Ponto(200, 200));
            IBehaviour textB = new PointsBehaviour();
            GameObject text = new GameObject(
                    "Score",
                    "700 50 0 0 0",
                    "0 0 0 1 1 0 1 1",
                    "0 0 0 0 0",
                    texte,
                    textB
            );


            IShape goShape = new ShapeImg("assets/GAMEOVER.jpg", 800, 600);
            Behaviour goBeh = new StaticBehaviour();
            gaOVER = new GameObject(
                    "Background",
                    "0 -33 0 0 0",
                    "0 0 0 1 1 0 1 1",
                    "0 0 0 0 0",
                    goShape,
                    goBeh
            );


            ((PescadorBehaviour)pescadorBehaviour).addObserver((Observer) textB);
            ((PescadorBehaviour)pescadorBehaviour).addObserver((Observer) heartBeh);

            ArrayList<IGameObject> gameObjects = new ArrayList<>();
            gameObjects.add(background);
            gameObjects.add(text);
            gameObjects.add(pescador);
            gameObjects.addAll(GameInitializer.createGameObjects());
            engine = new GameEngine();
            gameObjects.forEach(engine::addEnabled);
            engine.addEnabled(heart);

            GameWindow window = new GameWindow(engine.getEnabled(), engine);
            engine.onUpdateFrame(() -> {
                window.setGameObjects(engine.getEnabled());
                window.repaint();
            });

            engine.start();


        } catch (IOException e) {
            System.err.println("Erro ao iniciar o jogo: " + e.getMessage());
        }
    }

    public static void triggerGameOver() {
        engine.destroyall();
        engine.addEnabled(gaOVER);
    }
}
