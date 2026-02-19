import java.awt.*;
import java.io.IOException;

/**
 * Interface que define a forma visual dos objetos do jogo.
 * Responsável pelo desenho e atualização visual dos objetos.
 *
 * @author SUELLEN FERRAZ-90981, LUIS MOREIRA-81432, RODRIGO DAMÁSIO-85500
 * @version 1.0 (08/05/2025)
 */
public interface IShape {
    /**
     * Desenha a forma no contexto gráfico fornecido.
     *
     * @param g Objeto Graphics onde a forma será desenhada
     */
    void draw(Graphics g);

    /**
     * Atualiza a forma com base na transformação fornecida.
     *
     * @param transform Transformação a ser aplicada na forma
     */
    void update(ITransform transform);

    /**
     * Define o texto a ser exibido junto com a forma.
     *
     * @param text Texto a ser exibido
     */
    void setText(String text) throws IOException;

    /**
     * Cria e retorna uma cópia desta forma.
     *
     * @return Uma nova instância de IShape com as mesmas características
     */
    IShape clone();

    String getText();
}