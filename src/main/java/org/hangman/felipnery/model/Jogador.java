package org.hangman.felipnery.model;

import java.util.HashSet;
import java.util.Set;


public class Jogador {
    private int tentativasRestantes;
    private final Set<Character> letrasErradas;
    private final Set<Character> letrasCorretas;

    public Jogador(int maxTentativas) {
        this.tentativasRestantes = maxTentativas;
        this.letrasErradas = new HashSet<>();
        this.letrasCorretas = new HashSet<>();
    }

    // Getters e Setters
    public int getTentativasRestantes() {
        return tentativasRestantes;
    }

    public Set<Character> getLetrasErradas() {
        return letrasErradas;
    }

    public Set<Character> getLetrasCorretas() {
        return letrasCorretas;
    }

    public void decrementarTentativas() {
        this.tentativasRestantes--;
    }

    public void adicionarLetraErrada(char letra) {
        this.letrasErradas.add(letra);
    }

    public void adicionarLetraCorreta(char letra) {
        this.letrasCorretas.add(letra);
    }
}

