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
//class CaravelaTest {
//    private PeixeAranhaBehaviour behaviour;
//    private GameObject peixeAranha;
//    private GameEngine gameEngine;
//
//    @BeforeEach
//    void setUp() {
//        behaviour = new PeixeAranhaBehaviour();
//        GameObject caravela = new GameObject(
//            "PeixeAranha",
//            "0 0 0 0 1",
//            "100 100 20",
//            "0 0 0 0 0",
//            new ShapeText("PeixeAranha", new Font("Arial", Font.PLAIN, 12), Color.BLACK, new Ponto(100, 100)),
//            behaviour
//        );
//        gameEngine = GameEngine.getInstance();
//        behaviour.setGameObject(caravela);
//    }
//
//    @Test
//    void testClone() {
//        IBehaviour clonedBehaviour = behaviour.clone();
//        assertNotNull(clonedBehaviour);
//        assertTrue(clonedBehaviour instanceof PeixeAranhaBehaviour);
//        assertNotSame(behaviour, clonedBehaviour);
//    }
//}