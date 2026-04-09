package profesor;

import org.junit.jupiter.api.Test;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import static org.junit.jupiter.api.Assertions.*;

public class TecladoTest {

    @Test
    public void testLeeCadena() {
        String input = "Hola Mundo\n";
        Teclado.setInputStream(new ByteArrayInputStream(input.getBytes()));
        assertEquals("Hola Mundo", Teclado.LeeCadena());

        Teclado.setInputStream(new ByteArrayInputStream(new byte[0]));
        assertEquals("", Teclado.LeeCadena());
    }

    @Test
    public void testLeeCaracter() {
        String input = "S\n";
        Teclado.setInputStream(new ByteArrayInputStream(input.getBytes()));
        assertEquals('S', Teclado.LeeCaracter());

        Teclado.setInputStream(new ByteArrayInputStream(new byte[0]));
        assertEquals((char)0, Teclado.LeeCaracter());
    }

    @Test
    public void testLeeEntero() {
        String input = "123\n";
        Teclado.setInputStream(new ByteArrayInputStream(input.getBytes()));
        assertEquals(123, Teclado.LeeEntero());

        Teclado.setInputStream(new ByteArrayInputStream("abc\n".getBytes()));
        assertEquals(0, Teclado.LeeEntero());

        Teclado.setInputStream(new ByteArrayInputStream("\n".getBytes()));
        assertEquals(0, Teclado.LeeEntero());
    }

    @Test
    public void testLeeCadenaException() {
        InputStream exceptionStream = new InputStream() {
            @Override
            public int read() throws IOException {
                throw new IOException("Test Exception");
            }
        };
        Teclado.setInputStream(exceptionStream);
        assertEquals("", Teclado.LeeCadena());
        assertEquals((char)0, Teclado.LeeCaracter());
        assertEquals(0, Teclado.LeeEntero());
    }

    @Test
    public void testConstructor() {
        new Teclado();
    }
}
