/**
 * Classe que implementa a interface ITransform e gerencia informações de transformação de objetos no jogo,
 * incluindo posição, camada, ângulo e escala.
 *
 * @author LUIS MOREIRA-81432, RODRIGO DAMÁSIO-85500, SUELLEN FERRAZ-90981
 * @version 1.0 (29/03/2025)
 */
public class Transform implements ITransform {
    /** Ponto que representa a posição no espaço 2D */
    private Ponto p1;

    /** Camada de renderização do objeto */
    private int layer;

    /** Ângulo de rotação em graus */
    private double angle;

    /** Fator de escala */
    private double scale;

    /**
     * Construtor que cria um Transform a partir de uma string formatada.
     * O formato esperado é "x y layer angle scale" onde:
     * - x e y são as coordenadas de posição
     * - layer é a camada de renderização
     * - angle é o ângulo em graus
     * - scale é o fator de escala
     *
     * @param s String contendo os valores de transformação no formato especificado
     */
    public Transform(String s) {
        String[] split = s.split(" ");
        p1 = new Ponto(Double.parseDouble(split[0]), Double.parseDouble(split[1]));
        layer = Integer.parseInt(split[2]);
        angle = Double.parseDouble(split[3]);
        scale = Double.parseDouble(split[4]);
    }

    /**
     * Move o objeto alterando sua posição e camada.
     *
     * @param dPos   Ponto contendo o deslocamento em x e y
     * @param dlayer Alteração na camada de renderização
     */
    @Override
    public void move(Ponto dPos, int dlayer) {
        p1.move(dPos.getX(), dPos.getY());
        this.layer += dlayer;
    }

    /**
     * Rotaciona o objeto a partir da orientação atual.
     *
     * @param dTheta Variação do ângulo em graus
     */
    @Override
    public void rotate(double dTheta) {
        this.angle += dTheta;
    }

    /**
     * Altera a escala do objeto.
     *
     * @param dScale Variação do fator de escala
     */
    @Override
    public void scale(double dScale) {
        this.scale += dScale;
    }

    /**
     * Obtém a posição atual do objeto.
     *
     * @return Ponto com as coordenadas x,y atuais
     */
    @Override
    public Ponto position() {
        return this.p1;
    }

    /**
     * Obtém a camada atual de renderização.
     *
     * @return Número inteiro representando a camada
     */
    @Override
    public int layer() {
        return this.layer;
    }

    /**
     * Obtém o ângulo atual de rotação.
     *
     * @return Ângulo em graus
     */
    @Override
    public double angle() {
        return this.angle;
    }

    /**
     * Obtém o fator de escala atual.
     *
     * @return Fator de escala
     */
    @Override
    public double scale() {
        return this.scale;
    }

    /**
     * Converte o Transform para uma representação em string.
     * O formato de saída é "x y layer angle scale"
     *
     * @return String representando o estado atual do Transform
     */
    @Override
    public String toString() {
        return String.format("%s %d %.2f %.2f", p1.toString(), layer, angle, scale);
    }
}