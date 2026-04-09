package RMI;

import org.junit.jupiter.api.Test;
import juegos.interfaces.Trivial;
import profesor.Teclado;
import java.io.ByteArrayInputStream;
import java.rmi.RemoteException;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class ClienteTest {

    @Test
    public void testMainUsage() {
        Cliente.main(new String[]{});
    }

    @Test
    public void testMainInvalidPort() {
        Cliente.main(new String[]{"localhost", "not_a_number"});
    }

    @Test
    public void testPlay() throws RemoteException {
        Trivial mockTrivial = mock(Trivial.class);
        when(mockTrivial.getQuestion()).thenReturn("Pregunta 1");
        when(mockTrivial.checkAnswer(anyString())).thenReturn(true);

        String input = "Respuesta 1\nn\n";
        Teclado.setInputStream(new ByteArrayInputStream(input.getBytes()));

        Cliente.play(mockTrivial);

        verify(mockTrivial, times(1)).getQuestion();
    }

    @Test
    public void testPlayMultiple() throws RemoteException {
        Trivial mockTrivial = mock(Trivial.class);
        when(mockTrivial.getQuestion()).thenReturn("P1", "P2");
        when(mockTrivial.checkAnswer("A1")).thenReturn(true);
        when(mockTrivial.checkAnswer("A2")).thenReturn(false);

        String input = "A1\ns\nA2\nn\n";
        Teclado.setInputStream(new ByteArrayInputStream(input.getBytes()));

        Cliente.play(mockTrivial);

        verify(mockTrivial, times(2)).getQuestion();
        verify(mockTrivial, times(1)).checkAnswer("A1");
        verify(mockTrivial, times(1)).checkAnswer("A2");
    }

    @Test
    public void testConstructor() {
        new Cliente();
    }

    @Test
    public void testMainException() {
        // Trigger Naming.lookup exception with invalid URI
        Cliente.main(new String[]{" ", "1024"});
    }
}
