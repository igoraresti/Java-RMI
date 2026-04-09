package RMI;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class TriviaGame {
    private List<String> preguntas = new ArrayList<>();
    private List<String> respuestas = new ArrayList<>();
    private int numeropregunta = -1;

    public TriviaGame(String filename) {
        loadQuestions(filename);
    }

    public void loadQuestions(String filename) {
        File fichero = new File(filename);
        try (BufferedReader p = new BufferedReader(new FileReader(fichero))) {
            String line;
            while ((line = p.readLine()) != null) {
                preguntas.add(line);
                String answer = p.readLine();
                if (answer != null) {
                    respuestas.add(answer);
                }
            }
        } catch (IOException ex) {
            // Handled by empty lists
        }
    }

    public String getQuestion() {
        numeropregunta++;
        if (numeropregunta >= 0 && numeropregunta < preguntas.size()) {
            return preguntas.get(numeropregunta);
        }
        return "No hay más preguntas.";
    }

    public boolean checkAnswer(String answer) {
        if (numeropregunta >= 0 && numeropregunta < respuestas.size()) {
            return respuestas.get(numeropregunta).equals(answer);
        }
        return false;
    }

    // For testing purposes
    public int getNumeroPregunta() {
        return numeropregunta;
    }

    public void reset() {
        numeropregunta = -1;
    }
}
