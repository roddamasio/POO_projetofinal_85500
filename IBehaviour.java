import java.awt.event.*;
import java.util.List;

/**
 * Interface que define o comportamento dos objetos do jogo.
 * Contém métodos para gerenciar o ciclo de vida e interações dos objetos.
 *
 * @author SUELLEN FERRAZ-90981, LUIS MOREIRA-81432, RODRIGO DAMÁSIO-85500
 * @version 1.0 (08/05/2025)
 */
public interface IBehaviour {
    /**
     * Obtém o objeto do jogo associado a este comportamento.
     *
     * @return O objeto do jogo (IGameObject) associado
     */
    public IGameObject gameObject();

    /**
     * Define o objeto do jogo associado a este comportamento.
     *
     * @param go O objeto do jogo (IGameObject) a ser associado
     */
    public void gameObject(IGameObject go);

    /**
     * Método chamado durante a inicialização do objeto.
     * Executa ações necessárias para configuração inicial.
     */
    void onInit();

    /**
     * Método chamado quando o objeto é ativado.
     * Executa ações necessárias quando o objeto se torna ativo no jogo.
     */
    void onEnabled();

    /**
     * Método chamado quando o objeto é desativado.
     * Executa ações necessárias quando o objeto se torna inativo no jogo.
     */
    void onDisabled();

    /**
     * Método chamado quando o objeto é destruído.
     * Executa ações de limpeza necessárias antes da remoção do objeto.
     */
    void onDestroy();

    /**
     * Método chamado a cada atualização do jogo.
     * Processa a lógica do objeto baseada no tempo e entrada do usuário.
     *
     * @param dT Tempo decorrido desde a última atualização (em segundos)
     * @param ie Evento de entrada do usuário
     */
    void onUpdate(double dT, InputEvent ie);

    /**
     * Método chamado quando ocorre uma colisão.
     * Processa as interações com outros objetos do jogo.
     *
     * @param gol Lista de objetos com os quais houve colisão
     */
    void onCollision(List<IGameObject> gol);

    /**
     * Cria e retorna uma cópia deste comportamento.
     *
     * @return Uma nova instância de IBehaviour com as mesmas características
     */
    IBehaviour clone();
}