import java.awt.event.InputEvent;
import java.io.IOException;
import java.util.List;

/**
 * Classe que implementa um comportamento estático para objetos do jogo.
 * Estende a classe Behaviour e implementa métodos vazios para objetos que não precisam de comportamento dinâmico.
 *
 * @author SUELLEN FERRAZ-90981, LUIS MOREIRA-81432, RODRIGO DAMÁSIO-85500
 * @version 1.0 (08/05/2025)
 */
public class PointsBehaviour extends Behaviour implements Observer {

    private double points;
    private double basepoint = 2.5;

    /**
     * Método de atualização do objeto.
     * Não realiza nenhuma ação pois o comportamento é estático.
     * @param dT Tempo decorrido desde a última atualização
     * @param ie Evento de entrada do utilizador
     */
    @Override
    public void onUpdate(double dT, InputEvent ie) {
        try {
            object.shape().setText(String.format("%04d", (int)points));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Método de tratamento de colisões.
     * Não realiza nenhuma ação pois o comportamento é estático
     * @param gol Lista de objetos com os quais houve colisão
     */
    @Override
    public void onCollision(List<IGameObject> gol) {
    }

    /**
     * Cria e retorna uma nova instância de StaticBehaviour.
     * @return Uma nova instância de StaticBehaviour
     */
    @Override
    public Behaviour clone() {
        return new PointsBehaviour();
    }

    /**
     * Define o efeito da colisão com outro objeto.
     * Não realiza nenhuma ação, pois o comportamento é estático.
     * @param other Comportamento do outro objeto envolvido na colisão
     */
    @Override
    public void collideEffect(Behaviour other) {
    }

    @Override
    public void update(double points, int lifes, boolean gameOver) {
        this.points += points;
    }
}