//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import static org.junit.jupiter.api.Assertions.*;
//
//import java.awt.Color;
//import java.awt.Font;
//import java.awt.event.InputEvent;
//import java.util.ArrayList;
//import java.util.List;
//
//class PeixeAranhaBehaviourTest {
//    private PeixeAranhaBehaviour behaviour;
//    private GameObject peixeAranha;
//    private GameEngine gameEngine;
//
//    @BeforeEach
//    void setUp() {
//        behaviour = new PeixeAranhaBehaviour();
//        peixeAranha = new GameObject(
//            "PeixeAranha",
//            "0 0 0 0 1",
//            "100 100 20",
//            "0 0 0 0 0",
//            new ShapeText("PeixeAranha", new Font("Arial", Font.PLAIN, 12), Color.BLACK, new Ponto(100, 100)),
//            behaviour
//        );
//        gameEngine = GameEngine.getInstance();
//        behaviour.setGameObject(peixeAranha);
//    }
//
//    @Test
//    void testOnUpdate() {
//        double initialX = peixeAranha.transform().position().getX();
//        behaviour.onUpdate(1.0, null);
//        double finalX = peixeAranha.transform().position().getX();
//
//        assertTrue(finalX < initialX, "O peixe aranha deve se mover para a esquerda");
//    }
//
//    @Test
//    void testClone() {
//        IBehaviour clonedBehaviour = behaviour.clone();
//
//        assertNotNull(clonedBehaviour);
//        assertTrue(clonedBehaviour instanceof PeixeAranhaBehaviour);
//        assertNotSame(behaviour, clonedBehaviour);
//    }
//}