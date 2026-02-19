import java.awt.*;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.imageio.plugins.tiff.GeoTIFFTagSet;

/**
 * Classe que implementa uma forma visual baseada em imagem.
 * Implementa a interface IShape e gerencia o carregamento e desenho de imagens.
 *
 * @author SUELLEN FERRAZ-90981, LUIS MOREIRA-81432, RODRIGO DAMÁSIO-85500
 * @version 1.0 (08/05/2025)
 */
public class ShapeImg implements IShape {
    /** Imagem carregada para exibição */
    private Image image;

    /** Posição atual da imagem na tela */
    private Ponto position;

    /** Largura da imagem */
    private int width;

    /** Altura da imagem */
    private int height;

    /** Caminho do arquivo de imagem */
    private String imagePath;

    /**
     * Construtor que inicializa uma forma com imagem.
     *
     * @param imagePath Caminho do arquivo de imagem
     * @param width Largura desejada da imagem
     * @param height Altura desejada da imagem
     * @throws IOException Se houver erro ao carregar a imagem
     */
    public ShapeImg(String imagePath, int width, int height) throws IOException {
        this.imagePath = imagePath;
        this.image = ImageIO.read(new File(imagePath));
        this.width = width;
        this.height = height;
    }

    /**
     * Desenha a imagem no contexto gráfico fornecido.
     * Se a imagem não puder ser carregada, desenha um retângulo vermelho.
     *
     * @param g Objeto Graphics onde a imagem será desenhada
     */
    @Override
    public void draw(Graphics g) {
        if (image != null) {
            g.drawImage(image, (int) position.getX(), (int) position.getY(), width, height, null);
        } else {
            g.setColor(Color.RED);
            g.fillRect((int) position.getX(), (int) position.getY(), width, height);
        }
    }

    /**
     * Atualiza a posição da imagem com base na transformação fornecida.
     *
     * @param transform Transformação a ser aplicada na imagem
     */
    @Override
    public void update(ITransform transform) {
        this.position = transform.position();
    }

    /**
     * Define o texto a ser exibido junto com a imagem.
     * Método vazio pois imagens não exibem texto.
     * @param text Texto a ser exibido
     */
    @Override
    public void setText(String text) throws IOException {
        this.imagePath = text;
        this.image = ImageIO.read(new File(imagePath));
    }

    /**
     * Cria e retorna uma cópia desta forma com imagem.
     * @return Uma nova instância de ShapeImg com a mesma imagem e dimensões
     */
    @Override
    public IShape clone() {
        try {
            return new ShapeImg(imagePath, width, height);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String getText() {
        return "";
    }
}