/**
 * Classe que representa um objeto do jogo, gerenciando suas propriedades e comportamentos.
 * Implementa a interface IGameObject.
 *
 * @inv Um GameObject deve ter um nome, um transform associado e um collider
 * @author LUIS MOREIRA-81432, RODRIGO DAMÁSIO-85500, SUELLEN FERRAZ-90981
 * @version 1-10/02/2025
 */
public class GameObject implements IGameObject {
    private boolean disable = false;

    private String name;
    private ITransform transform;
    private ICollider collider;
    private IShape shape;
    private IBehaviour behaviour;
    private double velX;
    private double velY;
    private int dLayer;
    private double dTheta;
    private double dScale;

    /**
     * Construtor do GameObject.
     *
     * @param name Nome do objeto
     * @param transform String contendo informações de transformação
     * @param collider String contendo informações do colisor
     * @param motion String contendo informações de movimento (velX velY dLayer dTheta dScale)
     * @param Shape Forma visual do objeto
     * @param behaviour Comportamento do objeto
     */
    public GameObject(String name, String transform, String collider, String motion,
                     IShape Shape, IBehaviour behaviour) {
        this.name = name;
        this.transform = new Transform(transform);

        String[] mot = motion.split(" ");
        this.velX = Double.parseDouble(mot[0]);
        this.velY = Double.parseDouble(mot[1]);
        this.dLayer = Integer.parseInt(mot[2]);
        this.dTheta = Double.parseDouble(mot[3]);
        this.dScale = Double.parseDouble(mot[4]);

        String[] pt = collider.split(" ");

        if(pt.length == 3) {
            this.collider = new Circulo(collider, this.transform);
        } else {
            this.collider = new Poligono(collider, this.transform);
        }

        this.behaviour = behaviour;
        this.shape = Shape;
        this.behaviour.gameObject(this);
    }

    /**
     * Obtém a velocidade no eixo X.
     * @return Velocidade no eixo X
     */
    public double getVelX() {
        return velX;
    }

    /**
     * Obtém a velocidade no eixo Y.
     * @return Velocidade no eixo Y
     */
    public double getVelY() {
        return velY;
    }

    /**
     * Obtém a camada de renderização.
     * @return Número da camada
     */
    public int getdLayer() {
        return dLayer;
    }

    /**
     * Obtém a variação do ângulo.
     * @return Variação do ângulo
     */
    public double getdTheta() {
        return dTheta;
    }

    /**
     * Obtém a variação da escala.
     * @return Variação da escala
     */
    public double getdScale() {
        return dScale;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String name() {
        return this.name;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public ITransform transform() {
        return transform;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public ICollider collider() {
        return collider;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public IShape shape() {
        return shape;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public IBehaviour behaviour() {
        return behaviour;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String motion() {
        return velX + " " + velY + " " + dLayer + " " + dTheta + " " + dScale;
    }

    /**
     * Retorna uma representação em string do objeto.
     * @return String contendo nome, transformação e colisor do objeto
     */
    @Override
    public String toString() {
        return name + "\n" + transform.toString() + "\n" + collider.toString();
    }

    public void setShape(ShapeImg shape) {
        this.shape = shape;
    }

    public void markDisable(boolean dis) {
        this.disable = dis;
    }

    public boolean isDisabled() {
        return disable;
    }

}