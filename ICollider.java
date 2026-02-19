import java.awt.event.InputEvent;

/**
 * Interface que define as operações para detecção de colisões entre objetos do jogo.
 * Inclui métodos para movimentação, rotação, escala e verificação de colisões.
 *
 * @author SUELLEN FERRAZ-90981, LUIS MOREIRA-81432, RODRIGO DAMÁSIO-85500
 * @version 1.0 (08/05/2025)
 */
public interface ICollider {
    /**
     * Obtém o ponto central (centroide) do colisor.
     *
     * @return Ponto representando o centroide do colisor
     */
    Ponto centroid();

    /**
     * Move o colisor para uma nova posição.
     *
     * @param x Deslocamento na coordenada x
     * @param y Deslocamento na coordenada y
     */
    void move(double x, double y);

    /**
     * Rotaciona o colisor em torno do seu centroide.
     *
     * @param v Ângulo de rotação em graus
     */
    void rotate(double v);

    /**
     * Aplica um fator de escala ao colisor.
     *
     * @param scale Fator de escala a ser aplicado
     */
    void scale(double scale);

    /**
     * Verifica se há colisão com outro colisor.
     *
     * @param collider Colisor a ser verificado
     * @return true se houver colisão, false caso contrário
     */
    boolean colide(ICollider collider);

    /**
     * Verifica se há colisão com um círculo.
     *
     * @param circulo Círculo a ser verificado
     * @return true se houver colisão, false caso contrário
     */
    boolean colideComCirculo(Circulo circulo);

    /**
     * Verifica se há colisão com um polígono.
     *
     * @param poligono Polígono a ser verificado
     * @return true se houver colisão, false caso contrário
     */
    boolean colideComPoligono(Poligono poligono);

    /**
     * Atualiza o estado do colisor baseado no tempo decorrido e entrada do usuário.
     */
    void onUpdate();
}