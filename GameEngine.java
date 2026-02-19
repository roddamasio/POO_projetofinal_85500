import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.plaf.basic.BasicButtonUI;
import java.awt.*;
import java.awt.event.InputEvent;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.BiConsumer;

/**
 * Motor principal do jogo que gerencia objetos, colisões e loop do jogo.
 * Implementa a interface IGameEngine.
 * @author SUELLEN FERRAZ-90981, LUIS MOREIRA-81432, RODRIGO DAMÁSIO-85500
 * @version 1.0 (08/05/2025)
 */
public class GameEngine implements IGameEngine {
    private final ArrayList<IGameObject> enabled = new ArrayList<>();
    private final ArrayList<IGameObject> disabled = new ArrayList<>();
    private Runnable frameCallback;
    private BiConsumer<IGameObject, IGameObject> collisionCallback;
    private volatile InputEvent lastInputEvent = null;
    private final int FPS = 60;
    private double lastUpdateTime = 0;
    private double accumulator = 0;
    private static final AtomicBoolean running = new AtomicBoolean(false);
    private static Thread gameLoopThread;

    /**
     * Construtor da classe GameEngine.
     * @throws IOException Se houver erro ao inicializar recursos
     */
    public GameEngine() throws IOException {
        this.running.set(false);
    }

    /**
     * Processa entrada do usuário.
     * @param e Evento de entrada
     */
    public void userInput(InputEvent e) {
        this.lastInputEvent = e;
    }

    /**
     * Adiciona um objeto à lista de objetos ativos.
     * @param go Objeto a ser ativado
     */
    @Override
    public void addEnabled(IGameObject go) {
        enabled.add(go);
        disabled.removeIf(obj -> obj.equals(go));
    }


    /**
     * Adiciona um objeto à lista de objetos desativados.
     * @param go Objeto a ser desativado
     */
    @Override
    public void addDisable(IGameObject go) {
        disabled.add(go);
        enabled.removeIf(obj -> obj.equals(go));
    }

    /**
     * Ativa um objeto do jogo.
     * @param go Objeto a ser ativado
     */
    @Override
    public void enable(IGameObject go) {
        addEnabled(go);
    }

    /**
     * Desativa um objeto do jogo.
     * @param go Objeto a ser desativado
     */
    @Override
    public void disable(IGameObject go) {
        addDisable(go);
    }

    /**
     * Verifica se um objeto está ativo.
     * @param go Objeto a ser verificado
     * @return true se o objeto está ativo, false caso contrário
     */
    @Override
    public boolean isEnabled(IGameObject go) {
        return enabled.contains(go);
    }

    /**
     * Verifica se um objeto está desativado.
     * @param go Objeto a ser verificado
     * @return true se o objeto está desativado, false caso contrário
     */
    @Override
    public boolean isDisabled(IGameObject go) {
        return disabled.contains(go);
    }

    /**
     * Obtém a lista de objetos ativos.
     * @return Lista de objetos ativos
     */
    @Override
    public List<IGameObject> getEnabled() {
        return enabled;
    }

    /**
     * Obtém a lista de objetos desativados.
     * @return Lista de objetos desativados
     */
    @Override
    public List<IGameObject> getDisabled() {
        return disabled;
    }

    /**
     * Remove um objeto do jogo.
     * @param gOb Objeto a ser removido
     */
    @Override
    public void destroy(IGameObject gOb) {
        enabled.removeIf(obj -> obj.equals(gOb));
        disabled.removeIf(obj -> obj.equals(gOb));
    }

    /**
     * Remove todos os objetos do jogo.
     */
    @Override
    public void destroyall() {
        enabled.clear();
        disabled.clear();
    }

    /**
     * Verifica colisões entre objetos ativos.
     */
    public void checkCollisions() {
        List<IGameObject> copy = new ArrayList<>(enabled);
        int n = copy.size();
        for (int i = 0; i < n; i++) {
            IGameObject a = copy.get(i);
            for (int j = i + 1; j < n; j++) {
                IGameObject b = copy.get(j);
                if (a.collider().colide(b.collider())) {
                    a.behaviour().onCollision(List.of(b));
                    b.behaviour().onCollision(List.of(a));
                }
            }
        }
    }

    /**
     * Executa o loop principal do jogo.
     * @param frames Número de frames a executar
     */
    @Override
    public void run(int frames) {
        long currentTime = System.nanoTime();
        double deltaTime = (currentTime - lastUpdateTime) / 1_000_000_000.0;
        lastUpdateTime = currentTime;

        accumulator += deltaTime;
        while (accumulator >= 1.0 / FPS) {
            accumulator -= 1.0 / FPS;
            InputEvent e = lastInputEvent;
            lastInputEvent = null;

            for (IGameObject go : enabled) {
                go.behaviour().onUpdate(1.0 / FPS, e);
                go.collider().onUpdate();
            }

            frameCallback.run();
            checkCollisions();
            enabled.removeIf(IGameObject::isDisabled);
        }
    }

    /**
     * Define o callback a ser executado a cada frame.
     * @param frameCallback Callback a ser executado
     */
    @Override
    public void onUpdateFrame(Runnable frameCallback) {
        this.frameCallback = frameCallback;
    }

    /**
     * Define o callback a ser executado em colisões.
     * @param collisionCallback Callback a ser executado
     */
    @Override
    public void onCollisionEvent(BiConsumer<IGameObject, IGameObject> collisionCallback) {
        this.collisionCallback = collisionCallback;
    }

    /**
     * Inicia a execução do motor do jogo.
     */
    public void start() {
        if (running.get()) {
            return;
        }
        running.set(true);
        gameLoopThread = new Thread(() -> {
            lastUpdateTime = System.nanoTime();
            while (running.get()) {
                try {
                    run(1);
                    Thread.sleep(1000/FPS);

                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    running.set(false);
                }
            }
        });
        gameLoopThread.start();
    }

    /**
     * Para a execução do motor do jogo.
     */
    public static void stop() {
        running.set(false);
        if (gameLoopThread != null) {
            gameLoopThread.interrupt();
            gameLoopThread = null;
        }
    }
}