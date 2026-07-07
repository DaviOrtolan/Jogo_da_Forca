import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class ProjetoJogoDaForca {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> palavrasSecretas = new ArrayList<>(); // ArrayList irá conter 3 palavras secretas
        palavrasSecretas.add("cobra"); // cobra está no índice 0 e tem 5 letras
        palavrasSecretas.add("elefante"); // elefante está no índice 1 e tem 8 letras
        palavrasSecretas.add("girafa"); // girafa está no índice 2 e tem 6 letras

        Random random = new Random();
        int tamanhoDoArrayList = palavrasSecretas.size(); // descobrir o tamanho do ArrayList
        int indiceDaPalavraAleatoria = random.nextInt(tamanhoDoArrayList); // pega aleatóriamente um dos índices: 0, 1 ou 2
        String palavraSecreta = palavrasSecretas.get(indiceDaPalavraAleatoria); // seleciona uma palavra aleatória

        ArrayList<Character> letrasDescobertas = new ArrayList<>(); // ArrayList para armazenar as letras descobertas

        for (int i = 0; i < palavraSecreta.length(); i++) {
            letrasDescobertas.add('_'); // inicializa com traços cada letra 
        }

        int tentativas = 6; // número máximo de tentativas
        boolean palavraFoiDescoberta = false; // adiciona uma flag para verificar se a palavra foi descoberta

        // Enquanto a palavraFoiDescoberta não for descoberta ou ainda houver tentativas restantes, o programa continuará
        while (!palavraFoiDescoberta && tentativas > 0) {
            System.out.println();
            System.out.println("Palavra: " + letrasDescobertas);
            System.out.print("Chute uma letra: ");
            char chute = scanner.next().charAt(0);

            boolean acertou = false;
            for (int i = 0; i < palavraSecreta.length(); i++) { // passar por cada letra da palavra
                if (palavraSecreta.charAt(i) == chute) { // verifico cada letra da palavra secreta, se é igual ao chute
                    letrasDescobertas.set(i, chute); // se chute for igual, eu coloco na palavra, na posição certa
                    acertou = true;
                }
            }

            if (!acertou) {
                tentativas--;
                System.out.println("Você tem mais: " + tentativas + " tentativas");
            }

            // Verifica se a palavra foi completamente descoberta 
            palavraFoiDescoberta = !letrasDescobertas.contains('_');
        }

        if (palavraFoiDescoberta) {
            System.out.println("Parabéns, você acertou! A palavra era: " + palavraSecreta);
        } else {
            System.out.println("Você perdeu! A palavra era: " + palavraSecreta);
        }
    }
}
