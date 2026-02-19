import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

/**
 * Classe responsável por inicializar e criar os objetos do jogo.
 *
 * @author SUELLEN FERRAZ-90981, LUIS MOREIRA-81432, RODRIGO DAMÁSIO-85500
 * @version 1.0 (08/05/2025)
 */
public class GameInitializer {

    private static int X = 600;
    private static int space = 200;

    /**
     * Cria e retorna uma lista de objetos do jogo.
     * Este método inicializa todos os objetos do jogo, incluindo o pescador,
     * caravelas, peixes-aranha e percebes de diferentes tamanhos.
     *
     * @return ArrayList contendo todos os objetos do jogo inicializados
     * @throws IOException Se houver erro ao carregar as imagens dos objetos
     */
    public static ArrayList<IGameObject> createGameObjects() throws IOException {
        ArrayList<IGameObject> templates = new ArrayList<>();
        ArrayList<IGameObject> finale = new ArrayList<>();
        ArrayList<String> transf = new ArrayList<>();
        ArrayList<String> col = new ArrayList<>();

        transf.add(" 400 0 0 1");
        col.add("0 0 40");
        IShape caravelaShape = new ShapeImg("assets/caravela.png", 80, 80);
        IBehaviour caravelaBehaviour = new CaravelaBehaviour();
        IGameObject caravela = new GameObject(
                "Caravela",
                "600 400 0 0 1",
                "0 0 40",
                "-2 0 0 0 0",
                caravelaShape,
                caravelaBehaviour
        );
        templates.add(caravela);

        transf.add(" 400 0 0 1");
        col.add("0 0 40");
        IShape peixeAranhaShape = new ShapeImg("assets/peixe_aranha.png", 80, 80);
        IBehaviour aranhaBehaviour = new PeixeAranhaBehaviour();
        IGameObject peixeAranha = new GameObject(
                "Peixe-Aranha",
                "750 400 0 0 1",
                "0 0 40",
                "-3 0 0 0 0",
                peixeAranhaShape,
                aranhaBehaviour
        );
        templates.add(peixeAranha);

        transf.add(" 400 0 0 1");
        col.add("0 0 15");
        IShape percebeShapeTEN = new ShapeImg("assets/percebe.png", 80, 80);
        IBehaviour percebeBehaviour = new PercebeBehaviour(10);
        IGameObject percebeTEN = new GameObject(
                "Percebe",
                "900 400 0 0 1",
                "0 0 15",
                "-4 0 0 0 0",
                percebeShapeTEN,
                percebeBehaviour
        );
        templates.add(percebeTEN);

        transf.add(" 370 0 0 1");
        col.add("0 0 15");
        IShape percebeShapeTWENTY = new ShapeImg("assets/percebe.png", 110, 110);
        IBehaviour percebeBehaviourTWENTY = new PercebeBehaviour(20);
        IGameObject percebeTWENTY = new GameObject(
                "Percebe",
                "1050 370 0 0 1",
                "0 0 35",
                "-4 0 0 0 0",
                percebeShapeTWENTY,
                percebeBehaviourTWENTY
        );
        templates.add(percebeTWENTY);

        transf.add(" 340 0 0 1");
        col.add("0 0 40");
        IShape percebeShapeCINQ = new ShapeImg("assets/percebe.png", 150, 150);
        IBehaviour percebeBehaviourCINQ = new PercebeBehaviour(50);
        IGameObject percebeCINQ = new GameObject(
                "Percebe",
                "1200 340 0 0 1",
                "0 0 20",
                "-4 0 0 0 0",
                percebeShapeCINQ,
                percebeBehaviourCINQ
        );
        templates.add(percebeCINQ);

        Random rand = new Random();
        int currentX = X;

        for (int i = 0; i < 500; i++) {
            int index = rand.nextInt(templates.size());
            IGameObject template = templates.get(index);

            IGameObject novo = new GameObject(
                template.name(),
                currentX + transf.get(index),
                col.get(index),
                "-3 0 0 0 0",
                template.shape().clone(),
                template.behaviour().clone()
            );

            finale.add(novo);
            currentX += space;
        }

        return finale;
    }
}