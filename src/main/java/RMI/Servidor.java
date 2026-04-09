/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package RMI;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import juegos.interfaces.*;
/**
 *
 * @author Igor Aresti
 */
public class Servidor extends java.rmi.server.UnicastRemoteObject implements Trivial {

    private TriviaGame game;

    public Servidor() throws java.rmi.RemoteException {
        this("Trivial.txt");
    }

    public Servidor(String filename) throws java.rmi.RemoteException {
        super();
        game = new TriviaGame(filename);
    }

    @Override
    public String getQuestion() throws RemoteException {
        return game.getQuestion();
    }

    @Override
    public boolean checkAnswer(String answer) throws RemoteException {
        return game.checkAnswer(answer);
    }

    public static void main( String[] args ) {
        if (args.length < 1) {
            System.out.println("Usage: Servidor <port>");
            return;
        }
        System.out.println(args[0]);

        try {
            int port = Integer.parseInt(args[0]);
            Registry registry = LocateRegistry.createRegistry(port);

            Trivial cal = new Servidor();
            java.rmi.Naming.rebind( "//localhost:" + args[0] + "/PruebaRMI", cal );
            System.out.println("Servidor listo en el puerto " + args[0]);
        } catch( Exception e ) {
            e.printStackTrace();
        }
    }
}
