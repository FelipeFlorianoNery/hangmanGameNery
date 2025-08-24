// PACOTE: org.hangman.felipnery.game
package org.hangman.felipnery.game;

import org.hangman.felipnery.model.Forca;
import org.hangman.felipnery.model.ForcaStatus;
import org.hangman.felipnery.exception.LetterAlreadyGuessedException;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.Scanner;


public class Main {

    private static final List<String> PALAVRAS = Arrays.asList(
            "JAVA", "PROGRAMACAO", "TECNOLOGIA", "COMPUTADOR", "DIO", "DESENVOLVEDOR"
    );
    private static final int MAX_TENTATIVAS = 6;
    private static final Scanner scanner = new Scanner(System.in);
    private static final Random random = new Random();

    public static void main(String[] args) {

        String palavraSecreta = PALAVRAS.get(random.nextInt(PALAVRAS.size()));
        Forca jogo = new Forca(palavraSecreta, MAX_TENTATIVAS);

        System.out.println("Bem-vindo ao Jogo da Forca!");

        while (jogo.getStatus() == ForcaStatus.PENDENTE) {
            System.out.println("\n" + jogo);
            System.out.print("Adivinhe uma letra: ");
            String entrada = scanner.nextLine().toUpperCase();

            if (entrada.length() != 1 || !Character.isLetter(entrada.charAt(0))) {
                System.out.println("Entrada inválida. Por favor, digite uma única letra.");
                continue;
            }

            char letra = entrada.charAt(0);
            try {

                boolean acertou = jogo.tentarLetra(letra);
                if (acertou) {
                    System.out.println("Parabéns! Você acertou a letra.");
                } else {
                    System.out.println("Que pena! A letra '" + letra + "' não está na palavra.");
                }
            } catch (LetterAlreadyGuessedException e) {
                // Captura a exceção e exibe a mensagem de erro para o usuário
                System.out.println(e.getMessage());
            }
        }


        System.out.println("\n=====================================");
        if (jogo.getStatus() == ForcaStatus.VITORIA) {
            System.out.println("Parabéns, você VENCEU!");
            System.out.println("A palavra era: " + jogo.getPalavraSecreta());
        } else {
            System.out.println("Que pena, você PERDEU.");
            System.out.println("A palavra secreta era: " + jogo.getPalavraSecreta());
            System.out.println("\n" + jogo.desenharForca());
        }
        System.out.println("=====================================");
        scanner.close();
    }
}