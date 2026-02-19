/**
 * Interface que define as operações de transformação geométrica para objetos do jogo.
 * Inclui operações de movimento, rotação, escala e consultas de estado.
 *
 * @author SUELLEN FERRAZ-90981, LUIS MOREIRA-81432, RODRIGO DAMÁSIO-85500
 * @version 1.0 (08/05/2025)
 */
public interface ITransform  {
    /**
     * Move o objeto alterando sua posição e camada.
     * O movimento é realizado somando os deslocamentos nas coordenadas x e y,
     * e alterando a camada de renderização.
     *
     * @param dPos   Ponto contendo o deslocamento em x e y
     * @param dlayer Alteração na camada de renderização
     */
    public void move(Ponto dPos, int dlayer);

    /**
     * Rotaciona o objeto a partir da orientação atual.
     * O ângulo resultante é mantido no intervalo [0, 360) graus.
     *
     * @param dTheta Variação do ângulo em graus
     */
    public void rotate(double dTheta);

    /**
     * Altera a escala do objeto somando um valor ao fator de escala atual.
     *
     * @param dScale Valor a ser adicionado ao fator de escala
     */
    public void scale(double dScale);

    /**
     * Obtém a posição atual do objeto no espaço 2D.
     *
     * @return Ponto com as coordenadas x,y atuais
     */
    public Ponto position();

    /**
     * Obtém a camada atual de renderização do objeto.
     *
     * @return Número inteiro representando a camada
     */
    public int layer();

    /**
     * Obtém o ângulo atual de rotação do objeto.
     *
     * @return Ângulo em graus
     */
    public double angle();

    /**
     * Obtém o fator de escala atual do objeto.
     *
     * @return Fator de escala
     */
    public double scale();
}