import java.util.HashMap;
import java.util.Map;

/**
 * PADRÃO FLYWEIGHT - EXEMPLO SIMPLIFICADO
 * Este arquivo contém todas as classes necessárias para demonstrar o padrão.
 */

// 1. O FLYWEIGHT (CONCRETO)
// Esta classe armazena o ESTADO INTRÍNSECO (a cor).
// É o objeto que será compartilhado.
class LapisDeCor {
    private final String cor; // Estado Intrínseco: imutável e compartilhado

    public LapisDeCor(String cor) {
        this.cor = cor;
        System.out.println("[SISTEMA] Criando novo objeto físico de Lápis " + cor);
    }

    // O método de operação recebe o ESTADO EXTRÍNSECO (forma, x, y) por parâmetro.
    public void desenhar(String forma, int x, int y) {
        System.out.println("Filho desenhando: " + forma + " | Cor: " + cor + " | Posição: (" + x + "," + y + ")");
    }
}

// 2. A FÁBRICA (FLYWEIGHT FACTORY)
// Gerencia o estoque de lápis para garantir que não criemos objetos repetidos.
class FabricaDeLapis {
    // O "Estoque" (Pool) de objetos já criados
    private static final Map<String, LapisDeCor> estoque = new HashMap<>();

    public static LapisDeCor getLapis(String cor) {
        // Se o lápis dessa cor não existe no estoque, nós o fabricamos
        if (!estoque.containsKey(cor)) {
            estoque.put(cor, new LapisDeCor(cor));
        }
        // Retorna o lápis que já estava no estoque (ou o que acabou de ser criado)
        return estoque.get(cor);
    }

    public static int quantidadeNoEstoque() {
        return estoque.size();
    }
}

// 3. O CLIENTE (MAIN)
// Onde a mágica acontece e o cenário é montado.
public class ExemploFlyweight {
    public static void main(String[] args) {
        System.out.println("=== INÍCIO DA DEMONSTRAÇÃO FLYWEIGHT ===\n");

        // --- Ação 1: Filho 1 desenha um Sol ---
        LapisDeCor lapis1 = FabricaDeLapis.getLapis("Amarelo");
        lapis1.desenhar("Sol", 100, 100);

        // --- Ação 2: Filho 2 desenha uma Estrela ---
        // Note que ele pede "Amarelo" também. A fábrica não criará um novo objeto!
        LapisDeCor lapis2 = FabricaDeLapis.getLapis("Amarelo");
        lapis2.desenhar("Estrela", 200, 150);

        // --- Ação 3: Filho 1 desenha o Mar ---
        LapisDeCor lapis3 = FabricaDeLapis.getLapis("Azul");
        lapis3.desenhar("Mar", 0, 500);

        // --- Ação 4: Filho 2 desenha o Céu ---
        // Pede "Azul" novamente. O objeto será reutilizado.
        LapisDeCor lapis4 = FabricaDeLapis.getLapis("Azul");
        lapis4.desenhar("Céu", 0, 0);

        System.out.println("\n=== RESULTADOS DO COMPARTILHAMENTO ===");
        
        // Prova técnica de que os objetos são os mesmos na memória (mesmo endereço)
        System.out.println("Lápis Amarelo 1 é o MESMO que o 2? " + (lapis1 == lapis2));
        System.out.println("Lápis Azul 1 é o MESMO que o 2? " + (lapis3 == lapis4));
        
        System.out.println("\nTotal de objetos LapisDeCor criados na RAM: " + FabricaDeLapis.quantidadeNoEstoque());
        System.out.println("Total de desenhos realizados: 4");
        
        System.out.println("\nConclusão: Economizamos 50% de memória neste exemplo!");
    }
}