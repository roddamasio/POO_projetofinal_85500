import java.awt.event.InputEvent;
import java.io.IOException;

public class LifeBehaviour extends Behaviour implements Observer {
    private int lifes = 3;

    /**
     * Método responsável pela atualização constante a cada frame de um Behaviour
     * @param dT Tempo diferencial
     * @param ie o input dado pelo utilizador
     */
    @Override
    public void onUpdate(double dT, InputEvent ie)
    {
        try {
            switch (this.lifes){
                case 0:
                    Cliente.triggerGameOver();
                    break;
                case 1:
                    object.setShape(new ShapeImg("assets/coracao1.png", 140, 38));
                    break;
                case 2:
                    object.setShape(new ShapeImg("assets/coracao2.png", 140, 38));
                    break;
                case 3:
                    object.setShape(new ShapeImg("assets/coracao3.png", 140, 38));
                    break;
            }


        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void collideEffect(Behaviour other) throws IOException, InterruptedException {
    }

    @Override
    public IBehaviour clone()
    {
        return new LifeBehaviour();
    }

    @Override
    public void update(double points, int lifes, boolean gameOver) {
        this.lifes += lifes;
        this.onUpdate(0, null);
    }
}
