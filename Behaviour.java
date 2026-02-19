import java.awt.event.InputEvent;
import java.io.IOException;
import java.util.List;

/**
 * Classe Behaviour gere no fundo, toda a informacao para um tipo Behaviour
 * <p>Invariante: Um Behaviour pode ser PeixeAranha, um Percebe, Um Pescador, Uma Caravela ou ser Static.</p>
 * @author LUIS MOREIRA-81432, RODRIGO DAMÁSIO-85500, SUELLEN FERRAZ-90981
 * @version 1- 08/05/2025
 */

public abstract class Behaviour implements IBehaviour {

    protected static final double SPEED = 100;
    protected IGameObject object;
    protected int morePoints = 0;
    protected int loseLife = 0;

    /**
     * Devolve um GameObject que o Behaviour controla
     * @return devolve o GameObject que o Behaviour controla
     */
    @Override
    public IGameObject gameObject()
    {
        return object;
    }

    /**
     * @param go define um novo GameObject
     */
    @Override
    public void gameObject(IGameObject go)
    {
        this.object = go;
    }

    /**
     * Faz pré-definições iniciais, caso existam
     */
    @Override
    public void onInit()
    {

    }

    /**
     * Realiza algum movimento ou ação enquanto estão ativos, caso existam.
     */
    @Override
    public void onEnabled()
    {

    }

    /**
     * Realiza algum movimento ou ação enquanto estão desativados, caso existam.
     */
    @Override
    public void onDisabled(){}

    /**
     * Realiza algum movimento ou ação enquanto estão a ser destruídos, caso existam.
     */
    @Override
    public void onDestroy()
    {

    }

    /**
     * Método responsável pela atualização constante a cada frame de um Behaviour
     * @param dT Tempo diferencial
     * @param ie o input dado pelo utilizador
     */
    @Override
    public void onUpdate(double dT, InputEvent ie)
    {
    }

    /**
     * Método responsável por determinar o que acontece caso surja uma colisão
     * @param gol GameObjects colididos.
     */
    @Override
    public void onCollision(List<IGameObject> gol)
    {

    }

    /**
     * @param other O objeto que colidiu com objeto deste Behaviour
     * @throws IOException Avisa caso haja algum erro relacionado com ficheiros (imagens, neste caso)
     * @throws InterruptedException Avisa quando um thread é interrompido enquanto está a esperar, a dormir ou a executar uma operação bloqueada.
     */
    public abstract void collideEffect(Behaviour other) throws IOException, InterruptedException;

    public abstract IBehaviour clone();

    public void setGameObject(GameObject peixeAranha) {
    }
}
