package RMI;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import juegos.interfaces.Trivial;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import static org.junit.jupiter.api.Assertions.*;

public class ServidorTest {

    @TempDir
    Path tempDir;

    @Test
    public void testServidorMethods() throws IOException {
        Path trivialFile = tempDir.resolve("Trivial.txt");
        Files.writeString(trivialFile, "P1\nR1\n");

        Servidor servidor = new Servidor(trivialFile.toString());

        assertEquals("P1", servidor.getQuestion());
        assertTrue(servidor.checkAnswer("R1"));
        assertFalse(servidor.checkAnswer("Wrong"));
    }

    @Test
    public void testDefaultConstructor() throws RemoteException {
        Servidor servidor = new Servidor();
        assertNotNull(servidor);
    }

    @Test
    public void testMainInvalidArgs() {
        Servidor.main(new String[]{});
    }

    @Test
    public void testMainValidArgs() {
        // Run main with a port.
        Servidor.main(new String[]{"1026"});
    }

    @Test
    public void testMainException() {
        // Trigger exception in main by providing an invalid port (not a number)
        Servidor.main(new String[]{"invalid"});
    }
}
