/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package profesor;

/**
 *
 * @author alumno
 */
import java.io.*;

public class Teclado {
    private static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    public static void setInputStream(InputStream is) {
        br = new BufferedReader(new InputStreamReader(is));
    }

    public static char LeeCaracter() {
        char ch;
        try {
            String s = LeeCadena();
            ch = (s != null && s.length() > 0) ? s.charAt(0) : 0;
        } catch( Exception otro ) {
            ch = 0;
        }
        return ch;
    }

    public static String LeeCadena() {
        String str;
        try {
            str = br.readLine();
            if (str == null) str = "";
        } catch( Exception otro ) {
            str = "";
        }
        return str;
    }

    public static int LeeEntero() {
        int num = 0;
        String respuesta;
        try {
            String s = LeeCadena();
            if (s.trim().isEmpty()) {
                 respuesta = "Se ha introducido caracter no numérico";
                 num = 0;
            } else {
                num = Integer.parseInt( s.trim() );
                respuesta = String.valueOf(num);
            }
        } catch(NumberFormatException ex){
            respuesta="Se ha introducido caracter no numérico";
            num = 0;
        } catch( Exception otro ) {
            // This part is hard to reach with standard BufferedReader.readLine()
            // but kept for compatibility with original code logic
            respuesta="Otro tipo de excepcion";
            num = 0;
        }
        System.out.println("Su numero: "+respuesta);
        return num;
    }
}
