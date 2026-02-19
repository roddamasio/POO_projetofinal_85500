import java.awt.*;

/**
 * Classe que implementa uma forma de texto para renderização.
 * Responsável por desenhar e atualizar texto na tela do jogo.
 *
 * @author SUELLEN FERRAZ-90981, LUIS MOREIRA-81432, RODRIGO DAMÁSIO-85500
 * @version 1.0 (08/05/2025)
 */
public class ShapeText implements IShape {

    /** Texto a ser exibido */
    private String text;

    /** Fonte utilizada para renderizar o texto */
    private Font font;

    /** Cor do texto */
    private Color color;

    /** Posição onde o texto será renderizado */
    private Ponto position;

    /**
     * Construtor que inicializa um texto com fonte, cor e posição específicas.
     *
     * @param text Texto inicial
     * @param font Fonte a ser utilizada
     * @param color Cor do texto
     * @param position Posição onde o texto será renderizado
     */
    public ShapeText(String text, Font font, Color color, Ponto position) {
        this.text = text;
        this.font = font;
        this.color = color;
        this.position = position;
    }

    /**
     * Desenha o texto no contexto gráfico fornecido.
     *
     * @param g Objeto Graphics onde o texto será desenhado
     */
    @Override
    public void draw(Graphics g) {
        g.setFont(font);
        g.setColor(color);
        g.drawString(text, (int)position.getX(), (int)position.getY());
    }

    /**
     * Atualiza a posição do texto com base na transformação fornecida.
     *
     * @param transform Transformação a ser aplicada na posição do texto
     */
    @Override
    public void update(ITransform transform) {
        this.position = transform.position();
    }

    /**
     * Define um novo texto a ser exibido.
     *
     * @param text Novo texto a ser exibido
     */
    @Override
    public void setText(String text) {
        this.text = text;
    }

    /**
     * Cria e retorna uma cópia desta forma de texto.
     *
     * @return Uma nova instância de ShapeText com as mesmas características
     */
    @Override
    public IShape clone() {
        return new ShapeText(text, font, color, position);
    }

    @Override
    public String getText() {
        return text;
    }
}