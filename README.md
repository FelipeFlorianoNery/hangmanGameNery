# **Jogo da Forca em Java**
Este projeto é uma implementação do clássico jogo da Forca, desenvolvido em Java e executado em ambiente de console. O principal objetivo foi aplicar conceitos de Programação Orientada a Objetos (POO), incluindo encapsulamento, separação de responsabilidades, manipulação de exceções e uso de enums.
## **Funcionalidades**
- **Palavra Secreta**: O jogo escolhe uma palavra secreta de uma lista pré-definida.
- **Interação com o Usuário**: O jogador interage com o jogo via console, adivinhando uma letra por vez.
- **Feedback Visual**: A forca é desenhada no console, e cada erro do jogador adiciona uma nova parte ao desenho.
- **Controle de Tentativas**: O jogador tem um número limitado de tentativas para adivinhar a palavra.
- **Gerenciamento de Estado**: O jogo informa se o jogador acertou ou errou a letra, além de anunciar se ele venceu ou perdeu.
- **Tratamento de Exceções**: O jogo lida com entradas inválidas e com a tentativa de adivinhar a mesma letra mais de uma vez, utilizando uma exceção personalizada.
## **Estrutura do Projeto**
O projeto é organizado em pacotes para garantir a modularidade e a clareza do código, seguindo boas práticas de desenvolvimento em Java.

.

└── src

`    `└── org

`        `└── hangman

`            `└── felipnery

`                `├── exception

`                `│   └── LetterAlreadyGuessedException.java

`                `├── game

`                `│   └── Main.java

`                `└── model

`                    `├── Forca.java

`                    `├── ForcaStatus.java

`                    `└── Jogador.java

- org.hangman.felipnery.exception: Contém a exceção personalizada LetterAlreadyGuessedException, que é usada para tratar a lógica de repetição de letras.
- org.hangman.felipnery.model: Contém as classes que representam o modelo de dados do jogo:
  - Forca.java: Classe principal que gerencia a lógica do jogo.
  - Jogador.java: Gerencia o estado do jogador (tentativas, letras usadas).
  - ForcaStatus.java: Enum para o status do jogo (pendente, vitória, derrota).
- org.hangman.felipnery.game: Contém a classe Main.java, que é o ponto de entrada do programa, responsável pela interação com o usuário e pelo loop principal do jogo.

## **Tecnologias Utilizadas**
- **Linguagem**: Java
- **Paradigma**: Programação Orientada a Objetos (POO)
- **Ambiente**: Console
## **Autor**
**Felipe Nery**

