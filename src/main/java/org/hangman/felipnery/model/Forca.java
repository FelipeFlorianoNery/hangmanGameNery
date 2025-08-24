package org.hangman.felipnery.model;

import org.hangman.felipnery.exception.LetterAlreadyGuessedException;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class Forca {
    private final String palavraSecreta;
    private StringBuilder palavraOculta;
    private ForcaStatus status;
    private final Jogador jogador;
    private final Set<Character> letrasAdivinhadas;

    public Forca(String palavraSecreta, int maxTentativas) {
        if (palavraSecreta == null || palavraSecreta.isEmpty()) {
            throw new IllegalArgumentException("A palavra secreta não pode ser nula ou vazia.");
        }
        this.palavraSecreta = palavraSecreta.toUpperCase();
        this.palavraOculta = new StringBuilder("_".repeat(this.palavraSecreta.length()));
        this.status = ForcaStatus.PENDENTE;
        this.jogador = new Jogador(maxTentativas);
        this.letrasAdivinhadas = new HashSet<>();
    }

    public boolean tentarLetra(char letra) throws LetterAlreadyGuessedException {
        letra = Character.toUpperCase(letra);


        if (letrasAdivinhadas.contains(letra)) {
            throw new LetterAlreadyGuessedException("A letra '" + letra + "' já foi adivinhada. Tente outra!");
        }
        letrasAdivinhadas.add(letra);

        boolean letraEncontrada = false;
        if (palavraSecreta.indexOf(letra) >= 0) {

            jogador.adicionarLetraCorreta(letra);
            for (int i = 0; i < palavraSecreta.length(); i++) {
                if (palavraSecreta.charAt(i) == letra) {
                    palavraOculta.setCharAt(i, letra);
                }
            }
            letraEncontrada = true;
        } else {

            jogador.decrementarTentativas();
            jogador.adicionarLetraErrada(letra);
        }
        if (palavraOculta.toString().equals(palavraSecreta)) {
            status = ForcaStatus.VITORIA;
        } else if (jogador.getTentativasRestantes() <= 0) {
            status = ForcaStatus.DERROTA;
        }

        return letraEncontrada;
    }

    public String desenharForca() {
        int erros = jogador.getLetrasErradas().size();
        switch (erros) {
            case 0:
                return "  +---+\n  |   |\n      |\n      |\n      |\n      |\n=========";
            case 1:
                return "  +---+\n  |   |\n  O   |\n      |\n      |\n      |\n=========";
            case 2:
                return "  +---+\n  |   |\n  O   |\n  |   |\n      |\n      |\n=========";
            case 3:
                return "  +---+\n  |   |\n  O   |\n /|   |\n      |\n      |\n=========";
            case 4:
                return "  +---+\n  |   |\n  O   |\n /|\\  |\n      |\n      |\n=========";
            case 5:
                return "  +---+\n  |   |\n  O   |\n /|\\  |\n /    |\n      |\n=========";
            case 6:
                return "  +---+\n  |   |\n  O   |\n /|\\  |\n / \\  |\n      |\n=========";
            default:
                return "  +---+\n  |   |\n      |\n      |\n      |\n      |\n=========";
        }
    }

    public String getPalavraOculta() {
        return palavraOculta.toString().replace("", " ").trim();
    }

    public ForcaStatus getStatus() {
        return status;
    }

    public Jogador getJogador() {
        return jogador;
    }

    public String getPalavraSecreta() {
        return palavraSecreta;
    }

    @Override
    public String toString() {
        return "Palavra: " + getPalavraOculta() + "\n"
                + "Letras erradas: " + jogador.getLetrasErradas().stream().map(String::valueOf).collect(Collectors.joining(", ")) + "\n"
                + "Tentativas restantes: " + jogador.getTentativasRestantes() + "\n"
                + desenharForca();
    }
}