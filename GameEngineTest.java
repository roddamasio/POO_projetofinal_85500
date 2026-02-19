//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import static org.junit.jupiter.api.Assertions.*;
//
//import java.awt.Color;
//import java.awt.Font;
//import java.io.IOException;
//import java.util.List;
//
//public class GameEngineTest {
//    private GameEngine engine;
//    private IGameObject testObject;
//
//    @BeforeEach
//    void setUp() throws IOException {
//        engine = new GameEngine();
//        testObject = new GameObject(
//                "TestObject",
//                "0 0 0 0 1",
//                "0 0 20",
//                "0 0 0 0 0",
//                new ShapeText("Test", new Font("Arial", Font.PLAIN, 12), Color.BLACK, new Ponto(0, 0)),
//                new StaticBehaviour()
//        );
//    }
//
//    @Test
//    void testAddEnabledAndDisabled() {
//        engine.addEnabled(testObject);
//        assertTrue(engine.isEnabled(testObject));
//        assertFalse(engine.isDisabled(testObject));
//
//        engine.addDisable(testObject);
//        assertFalse(engine.isEnabled(testObject));
//        assertTrue(engine.isDisabled(testObject));
//    }
//
//    @Test
//    void testEnableDisable() {
//        engine.enable(testObject);
//        assertTrue(engine.isEnabled(testObject));
//
//        engine.disable(testObject);
//        assertTrue(engine.isDisabled(testObject));
//        assertFalse(engine.isEnabled(testObject));
//    }
//
//    @Test
//    void testGetEnabledAndDisabled() {
//        engine.addEnabled(testObject);
//        List<IGameObject> enabled = engine.getEnabled();
//        assertEquals(1, enabled.size());
//        assertTrue(enabled.contains(testObject));
//
//        engine.addDisable(testObject);
//        List<IGameObject> disabled = engine.getDisabled();
//        assertEquals(1, disabled.size());
//        assertTrue(disabled.contains(testObject));
//    }
//
//    @Test
//    void testDestroyAll() {
//        IGameObject object1 = new GameObject(
//                "Object1",
//                "0 0 0 0 1",
//                "0 0 20",
//                "0 0 0 0 0",
//                new ShapeText("Test1", new Font("Arial", Font.PLAIN, 12), Color.BLACK, new Ponto(0, 0)),
//                new StaticBehaviour()
//        );
//
//        IGameObject object2 = new GameObject(
//                "Object2",
//                "0 0 0 0 1",
//                "0 0 20",
//                "0 0 0 0 0",
//                new ShapeText("Test2", new Font("Arial", Font.PLAIN, 12), Color.BLACK, new Ponto(0, 0)),
//                new StaticBehaviour()
//        );
//
//        engine.addEnabled(object1);
//        engine.addEnabled(object2);
//        assertEquals(2, engine.getEnabled().size());
//
//        engine.destroyall();
//        assertEquals(0, engine.getEnabled().size());
//        assertEquals(0, engine.getDisabled().size());
//    }
//
//    @Test
//    void testLifeSystem() {
//        assertEquals(3, GameEngine.getLifes());
//    }
//
//
//    @Test
//    void testScore() {
//        double initialScore = 0;
//        engine.moreScore(100);
//        engine.run(1);
//    }
//}