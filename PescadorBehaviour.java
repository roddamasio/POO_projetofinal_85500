import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe que define o comportamento do Pescador no jogo.
 * Estende a classe Behaviour e implementa os comportamentos específicos do personagem principal,
 * incluindo mecânicas de pulo.
 * @author SUELLEN FERRAZ-90981, LUIS MOREIRA-81432, RODRIGO DAMÁSIO-85500
 * @version 1.0 (08/05/2025)
 */
public class PescadorBehaviour extends Behaviour implements Subject {
    private boolean isJumping = false;
    private double velocityY = 0;
    private final double jumpStrength = -20.0;
    private final double extraJumpStrength = -15.0;
    private final double gravity = 0.8;
    private final double groundY = 360;

    private List<Observer> listeners = new ArrayList<>();
    private int lesslife = 0;
    private double morePoints = 0;
    private boolean gameOver = false;


    @Override
    public void addObserver(Observer o) {
        listeners.add(o);
    }

    @Override
    public void removeObserver(Observer o) {
        listeners.remove(o);
    }


    public void notifyObservers() {
        for (Observer ob : listeners) {
            ob.update(morePoints, lesslife, gameOver);
        }
    }

    public void setMorePoints(double points) {
        this.morePoints = points;
    }

    public void setLesslife(int lifes) {
        this.lesslife = lifes;
    }


    /**
     * Atualiza o estado do Pescador a cada frame.
     * Gerencia os pulos e a aplicação da gravidade ao personagem.
     * @param dT Tempo decorrido desde a última atualização em segundos
     * @param ie Evento de entrada do usuário
     */
    @Override
    public void onUpdate(double dT, InputEvent ie) {
        if (ie != null && ie.getID() == KeyEvent.KEY_PRESSED) {
            KeyEvent ke = (KeyEvent) ie;
            if (ke.getKeyCode() == KeyEvent.VK_SPACE) {
                if (!isJumping) {
                    isJumping = true;
                    velocityY = jumpStrength;
                    Sounds.play("sounds/Jump.wav");
                } else {
                    velocityY = extraJumpStrength;
                    Sounds.play("sounds/Jump.wav");
                }
            }
        }

        if (isJumping) {
            velocityY += gravity;

            double currentY = object.transform().position().getY();
            double newY = currentY + velocityY;

            if (newY >= groundY) {
                newY = groundY;
                isJumping = false;
                velocityY = 0;
            }

            double deltaY = newY - currentY;
            object.transform().move(new Ponto(0, deltaY), 0);
        }
    }

    /**
     * Processa as colisões do Pescador com outros objetos.
     * Verifica cada objeto colidido e aplica o efeito apropriado.
     * @param gol Lista de objetos com os quais houve colisão
     */
    @Override
    public void onCollision(List<IGameObject> gol) {
        for (IGameObject go : gol) {
            Behaviour another = (Behaviour) go.behaviour();
            collideEffect(another);
        }
    }

    /**
     * Cria e retorna uma nova instância de PescadorBehaviour.
     * @return Uma nova instância de PescadorBehaviour
     */
    @Override
    public IBehaviour clone() {
        return new PescadorBehaviour();
    }

    /**
     * Define o efeito da colisão do Pescador.
     * Método vazio pois as colisões são tratadas pelos outros objetos.
     *
     * @param other Comportamento do outro objeto envolvido na colisão
     */
    @Override
    public void collideEffect(Behaviour other) {

    }
}