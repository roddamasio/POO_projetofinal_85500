import javax.sound.sampled.*;
import java.io.File;

/**
 * Classe utilitária para reprodução de arquivos de áudio no jogo.
 * Fornece funcionalidade para tocar arquivos de som de forma simples.
 *
 * @author SUELLEN FERRAZ-90981, LUIS MOREIRA-81432, RODRIGO DAMÁSIO-85500
 * @version 1.0 (08/05/2025)
 */
public class Sounds {

    /**
     * Reproduz um arquivo de áudio especificado pelo caminho.
     * Se ocorrer algum erro durante a reprodução, o método retorna silenciosamente.
     *
     * @param filePath Caminho do arquivo de áudio a ser reproduzido
     */
    public static void play(String filePath) {
        try {
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(new File(filePath));
            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();
        } catch (Exception e) {
            return;
        }
    }
}