import java.awt.event.InputEvent;
import java.io.IOException;
import java.util.List;

/**
 * Classe que define o comportamento das caravelas no jogo.
 * Estende a classe abstrata Behaviour e implementa o movimento e colisões das caravelas.
 *
 * @author SUELLEN FERRAZ-90981, LUIS MOREIRA-81432, RODRIGO DAMÁSIO-85500
 * @version 1.0 (08/05/2025)
 */

public class CaravelaBehaviour extends Behaviour {

    /**
     * Atualiza a posição da caravela a cada frame.
     * Move a caravela horizontalmente da direita para a esquerda.
     *
     * @param dT tempo diferencial entre frames
     * @param ie evento de entrada (não utilizado)
     */

    @Override
    public void onUpdate(double dT, InputEvent ie)
    {
        double deltaX = -SPEED * dT;
        object.transform().move(new Ponto(deltaX, 0), 0);
    }

    /**
     * Processa as colisões da caravela com outros objetos.
     *
     * @param gol lista de objetos com os quais houve colisão
     */

    @Override
    public void onCollision(List<IGameObject> gol) {
        for (IGameObject go : gol)
        {
            Behaviour other = (Behaviour) go.behaviour();
            try {
                this.collideEffect(other);
            } catch (IOException | InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }


    /**
     * Cria uma nova instância do comportamento da caravela.
     *
     * @return uma nova instância de CaravelaBehaviour
     */

    @Override
    public IBehaviour clone() {
        return new CaravelaBehaviour();
    }

    /**
     * Define o efeito da colisão da caravela com outro objeto.
     * Reproduz um som e remove uma vida do jogador quando ocorre colisão.
     *
     * @param other comportamento do outro objeto na colisão
     * @throws IOException caso ocorra erro ao reproduzir o som
     */

    @Override
    public void collideEffect(Behaviour other) throws IOException, InterruptedException {

        Sounds.play("sounds/AHH.wav");
        object.markDisable(true);
        Cliente.triggerGameOver();
    }
}
