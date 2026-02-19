import java.awt.event.InputEvent;
import java.util.List;

/**
 * Classe que implementa um comportamento estático para objetos do jogo.
 * Estende a classe Behaviour e implementa métodos vazios para objetos que não precisam de comportamento dinâmico.
 *
 * @author SUELLEN FERRAZ-90981, LUIS MOREIRA-81432, RODRIGO DAMÁSIO-85500
 * @version 1.0 (08/05/2025)
 */
public class StaticBehaviour extends Behaviour {

    /**
     * Método de atualização do objeto.
     * Não realiza nenhuma ação pois o comportamento é estático.
     *
     * @param dT Tempo decorrido desde a última atualização
     * @param ie Evento de entrada do usuário
     */
    @Override
    public void onUpdate(double dT, InputEvent ie) {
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
     *
     * @return Uma nova instância de StaticBehaviour
     */
    @Override
    public Behaviour clone() {
        return new StaticBehaviour();
    }

    /**
     * Define o efeito da colisão com outro objeto.
     * Não realiza nenhuma ação pois o comportamento é estático.
     *
     * @param other Comportamento do outro objeto envolvido na colisão
     */
    @Override
    public void collideEffect(Behaviour other) {
    }
}