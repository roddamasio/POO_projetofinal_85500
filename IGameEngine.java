import java.util.List;
import java.util.function.BiConsumer;

/**
 * Interface que define as operações principais do motor do jogo.
 * Gerencia o ciclo de vida dos objetos e suas interações.
 *
 * @author SUELLEN FERRAZ-90981, LUIS MOREIRA-81432, RODRIGO DAMÁSIO-85500
 * @version 1.0 (08/05/2025)
 */
public interface IGameEngine {
    /**
     * Adiciona um objeto à lista de objetos ativos.
     *
     * @param go Objeto do jogo a ser ativado
     */
    public void addEnabled(IGameObject go);

    /**
     * Adiciona um objeto à lista de objetos desativados.
     *
     * @param go Objeto do jogo a ser desativado
     */
    public void addDisable(IGameObject go);

    /**
     * Ativa um objeto do jogo.
     *
     * @param go Objeto do jogo a ser ativado
     */
    public void enable(IGameObject go);

    /**
     * Desativa um objeto do jogo.
     *
     * @param go Objeto do jogo a ser desativado
     */
    public void disable(IGameObject go);

    /**
     * Verifica se um objeto está ativo.
     *
     * @param go Objeto do jogo a ser verificado
     * @return true se o objeto está ativo, false caso contrário
     */
    public boolean isEnabled(IGameObject go);

    /**
     * Verifica se um objeto está desativado.
     *
     * @param go Objeto do jogo a ser verificado
     * @return true se o objeto está desativado, false caso contrário
     */
    public boolean isDisabled(IGameObject go);

    /**
     * Obtém a lista de objetos ativos.
     *
     * @return Lista de objetos ativos no jogo
     */
    public List<IGameObject> getEnabled();

    /**
     * Obtém a lista de objetos desativados.
     *
     * @return Lista de objetos desativados no jogo
     */
    public List<IGameObject> getDisabled();

    /**
     * Remove um objeto do jogo.
     *
     * @param go Objeto do jogo a ser destruído
     */
    public void destroy(IGameObject go);

    /**
     * Remove todos os objetos do jogo.
     */
    public void destroyall();

    /**
     * Executa o loop principal do jogo pelo número especificado de frames.
     *
     * @param frames Número de frames a serem executados
     */
    public void run(int frames);

    /**
     * Verifica colisões entre objetos ativos.
     */
    public void checkCollisions();

    /**
     * Define um callback a ser executado a cada frame.
     *
     * @param callback Runnable a ser executado
     */
    default void onUpdateFrame(Runnable callback) {}

    /**
     * Define um callback a ser executado quando ocorre uma colisão.
     *
     * @param callback BiConsumer que recebe os dois objetos que colidiram
     */
    default void onCollisionEvent(BiConsumer<IGameObject, IGameObject> callback) {}
}