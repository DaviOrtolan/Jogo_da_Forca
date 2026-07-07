# 🎮 Projeto: Jogo da Forca em Java

Este é um projeto simples de **Jogo da Forca** desenvolvido no terminal utilizando a linguagem Java. O principal objetivo deste repositório foi consolidar conceitos fundamentais de **lógica de programação** e manipulação de estruturas de dados básicas.

## Conceitos Praticados

Durante o desenvolvimento deste jogo, pude aplicar e treinar os seguintes conceitos:

- **Estruturas de Repetição (`while` e `for`):** Utilizadas para manter o jogo rodando enquanto o jogador tiver tentativas e para percorrer as letras das palavras.
- **Estruturas Condicionais (`if` / `else`):** Aplicadas para validar se o jogador acertou a letra, se perdeu vidas ou se venceu o jogo.
- **Coleções Dinâmicas (`ArrayList`):** Usadas tanto para armazenar o banco de palavras secretas quanto para gerenciar e atualizar dinamicamente as letras que o jogador vai descobrindo (trocando o `_` pela letra correta).
- **Geração de Números Aleatórios (`Random`):** Utilizada para sortear uma palavra diferente a cada nova partida.
- **Entrada de Dados (`Scanner`):** Para capturar os palpites do usuário via teclado.

## Como o Jogo Funciona

1. O programa escolhe aleatoriamente um animal de uma lista pré-definida (`cobra`, `elefante` ou `girafa`).
2. A palavra é exibida mascarada (ex: `_ _ _ _ _`).
3. O jogador tem **6 tentativas** para adivinhar todas as letras.
4. A cada acerto, a letra é revelada na posição correta. A cada erro, o número de tentativas diminui.
5. O jogo termina quando o jogador descobre a palavra completa (Vitória) ou quando as tentativas esgotam (Derrota).

## Como Executar o Projeto

Se você quiser rodar o jogo na sua máquina:

1. Certifique-se de ter o **JDK (Java Development Kit)** instalado (versão 8 ou superior).
2. Clone este repositório:
   ```bash
   git clone [https://github.com/SEU-USUARIO/NOME-DO-REPOSITORIO.git](https://github.com/SEU-USUARIO/NOME-DO-REPOSITORIO.git)
