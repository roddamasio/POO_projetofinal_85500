import java.awt.event.InputEvent;
import java.util.List;

/**
 * Classe que define o comportamento do Peixe Aranha no jogo.
 * Estende a classe Behaviour e implementa os comportamentos específicos deste inimigo.
 *
 * @author SUELLEN FERRAZ-90981, LUIS MOREIRA-81432, RODRIGO DAMÁSIO-85500
 * @version 1.0 (08/05/2025)
 */
public class PeixeAranhaBehaviour extends Behaviour {

    /**
     * Atualiza o estado do Peixe Aranha a cada frame.
     * Move o peixe para a esquerda com velocidade constante.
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
     * Processa as colisões do Peixe Aranha com outros objetos.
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
     * Cria e retorna uma nova instância de PeixeAranhaBehaviour.
     *
     * @return Uma nova instância de PeixeAranhaBehaviour
     */
    @Override
    public IBehaviour clone() {
        return new PeixeAranhaBehaviour();
    }

    /**
     * Define o efeito da colisão do Peixe Aranha.
     * Reproduz um som, reduz uma vida do jogador e desativa o objeto.
     *
     * @param other Comportamento do outro objeto envolvido na colisão
     */
    @Override
    public void collideEffect(Behaviour other) {
        Sounds.play("sounds/HUUUUU.wav");
        PescadorBehaviour pescador = (PescadorBehaviour) other;

        pescador.setLesslife(-1);
        pescador.notifyObservers();
        pescador.setLesslife(0);

        object.markDisable(true);
    }
}