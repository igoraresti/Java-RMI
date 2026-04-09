package RMI;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import static org.junit.jupiter.api.Assertions.*;

public class TriviaGameTest {

    @TempDir
    Path tempDir;

    @Test
    public void testLoadAndPlay() throws IOException {
        Path trivialFile = tempDir.resolve("Trivial.txt");
        Files.writeString(trivialFile, "Pregunta 1\nRespuesta 1\nPregunta 2\nRespuesta 2\n");

        TriviaGame game = new TriviaGame(trivialFile.toString());

        assertEquals("Pregunta 1", game.getQuestion());
        assertTrue(game.checkAnswer("Respuesta 1"));
        assertFalse(game.checkAnswer("Wrong"));

        assertEquals("Pregunta 2", game.getQuestion());
        assertTrue(game.checkAnswer("Respuesta 2"));

        assertEquals("No hay más preguntas.", game.getQuestion());
        assertFalse(game.checkAnswer("Any"));
    }

    @Test
    public void testEmptyFile() throws IOException {
        Path trivialFile = tempDir.resolve("Empty.txt");
        Files.writeString(trivialFile, "");

        TriviaGame game = new TriviaGame(trivialFile.toString());
        assertEquals("No hay más preguntas.", game.getQuestion());
    }

    @Test
    public void testFileNotFound() {
        TriviaGame game = new TriviaGame("nonexistent.txt");
        assertEquals("No hay más preguntas.", game.getQuestion());
    }

    @Test
    public void testReset() throws IOException {
        Path trivialFile = tempDir.resolve("Trivial.txt");
        Files.writeString(trivialFile, "P1\nR1\n");
        TriviaGame game = new TriviaGame(trivialFile.toString());

        game.getQuestion();
        game.reset();
        assertEquals("P1", game.getQuestion());
    }

    @Test
    public void testGetNumeroPregunta() throws IOException {
        Path trivialFile = tempDir.resolve("Trivial.txt");
        Files.writeString(trivialFile, "P1\nR1\n");
        TriviaGame game = new TriviaGame(trivialFile.toString());
        assertEquals(-1, game.getNumeroPregunta());
        game.getQuestion();
        assertEquals(0, game.getNumeroPregunta());
    }

    @Test
    public void testOddNumberOfLines() throws IOException {
        Path trivialFile = tempDir.resolve("Odd.txt");
        Files.writeString(trivialFile, "P1\nR1\nP2\n");
        TriviaGame game = new TriviaGame(trivialFile.toString());
        assertEquals("P1", game.getQuestion());
        assertEquals("P2", game.getQuestion());
        assertEquals("No hay más preguntas.", game.getQuestion());
        // Since P2 has no answer loaded in the list
        assertFalse(game.checkAnswer("Any"));
    }
}
