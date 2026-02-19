import java.awt.event.InputEvent;
import java.util.List;

/**
 * Classe que define o comportamento do Percebe no jogo.
 * Estende a classe Behaviour e implementa os comportamentos específicos deste objeto coletável.
 *
 * @author SUELLEN FERRAZ-90981, LUIS MOREIRA-81432, RODRIGO DAMÁSIO-85500
 * @version 1.0 (08/05/2025)
 */
public class PercebeBehaviour extends Behaviour {

    /** Tamanho do percebe que influencia na pontuação */
    private int length;

    /**
     * Construtor que inicializa um comportamento de Percebe.
     *
     * @param length Tamanho do percebe que determina a pontuação
     */
    public PercebeBehaviour(int length) {
        this.length = length;
    }

    /**
     * Atualiza o estado do Percebe a cada frame.
     * Move o percebe para a esquerda com velocidade constante.
     *
     * @param dT Tempo decorrido desde a última atualização em segundos
     * @param ie Evento de entrada do usuário
     */
    @Override
    public void onUpdate(double dT, InputEvent ie) {
        double deltaX = -SPEED * dT;
        object.transform().move(new Ponto(deltaX, 0), 0);
    }

    /**
     * Processa as colisões do Percebe com outros objetos.
     * Verifica cada objeto colidido e aplica o efeito apropriado.
     *
     * @param gol Lista de objetos com os quais houve colisão
     */
    @Override
    public void onCollision(List<IGameObject> gol) {
        for (IGameObject go : gol) {
            Behaviour other = (Behaviour) go.behaviour();
            this.collideEffect(other);
        }
    }

    /**
     * Cria e retorna uma nova instância de PercebeBehaviour.
     *
     * @return Uma nova instância de PercebeBehaviour com o mesmo tamanho
     */
    @Override
    public IBehaviour clone() {
        return new PercebeBehaviour(length);
    }

    /**
     * Define o efeito da colisão do Percebe.
     * Reproduz um som, aumenta a pontuação baseada no tamanho e desativa o objeto.
     *
     * @param other Comportamento do outro objeto envolvido na colisão
     */
    @Override
    public void collideEffect(Behaviour other) {
        Sounds.play("sounds/IAUUU.wav");

        PescadorBehaviour pescador = (PescadorBehaviour) other;
        pescador.setMorePoints(length);
        pescador.notifyObservers();
        pescador.setMorePoints(0);

        object.markDisable(true);
    }
}