package juegos.interfaces;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Trivial extends Remote {
    String getQuestion() throws RemoteException;
    boolean checkAnswer(String answer) throws RemoteException;
}
