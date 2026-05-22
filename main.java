import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class TreeType {
    private final String especie;
    private final String textura;
    private final String cor;

    public TreeType(String especie, String textura, String cor) {
        this.especie = especie;
        this.textura = textura;
        this.cor = cor;
    }
}

class TreeTypeFactory {
    private static final Map<String, TreeType> tipos = new HashMap<>();

    public static TreeType getTreeType(String especie, String textura, String cor) {
        String key = especie + "|" + textura + "|" + cor;
        return tipos.computeIfAbsent(key, k -> new TreeType(especie, textura, cor));
    }

    public static int getFlyweightCount() {
        return tipos.size();
    }
}

class Tree {
    private final int x, y;
    private final double altura;
    private final double sombra;
    private final int galhos;
    private final TreeType tipo; 

    public Tree(int x, int y, double altura, double sombra, int galhos, TreeType tipo) {
        this.x = x;
        this.y = y;
        this.altura = altura;
        this.sombra = sombra;
        this.galhos = galhos;
        this.tipo = tipo;
    }
}

class TreeWithoutFlyweight {
    private final int x, y;
    private final double altura;
    private final double sombra;
    private final int galhos;
    private final String especie;
    private final String textura;
    private final String cor;

    public TreeWithoutFlyweight(int x, int y, double altura, double sombra, int galhos,
                                String especie, String textura, String cor) {
        this.x = x;
        this.y = y;
        this.altura = altura;
        this.sombra = sombra;
        this.galhos = galhos;
        this.especie = especie;
        this.textura = textura;
        this.cor = cor;
    }
}

public class AmazoniaFlyweight {

    private static long calculoMemoriaComFlyweight(int numArvore, int numTipos) {
        long memoriaTiposFlyweight = numTipos * 64L;
        long memoryForTrees = numArvore * 48L;
        return memoriaTiposFlyweight + memoryForTrees;
    }

    private static long calculoMemoriaSemFlyweight(int numArvore, int numTipos) {
        long memoryForTrees = numArvore * 56L;
        return memoryForTrees;
    }

    public static void main(String[] args) {
        int numberOfTrees = 10_000_000;
        int numberOfSpecies = 500; 

        System.out.println("=== Simulação de memória para " + numberOfTrees + " árvores ===");
        System.out.println("Número de espécies (tipos diferentes): " + numberOfSpecies);
        System.out.println();

        long memoriaComFlyweight = calculoMemoriaComFlyweight(numberOfTrees, numberOfSpecies);
        long memoriaSemFlyweight = calculoMemoriaSemFlyweight(numberOfTrees, numberOfSpecies);

        System.out.printf("Memória total COM Flyweight:   %,.2f MB%n", memoriaComFlyweight / (1024.0 * 1024));
        System.out.printf("Memória total SEM Flyweight:   %,.2f MB%n", memoriaSemFlyweight / (1024.0 * 1024));
        System.out.printf("Economia de memória:           %,.2f MB (%.1f%% menos)%n",
                (memoriaSemFlyweight - memoriaComFlyweight) / (1024.0 * 1024),
                100.0 * (memoriaSemFlyweight - memoriaComFlyweight) / memoriaSemFlyweight);

        System.out.println("\n--- Custo por árvore individual ---");
        System.out.printf("Com Flyweight:   ~%.1f bytes/árvore%n", (double) memoriaComFlyweight / numberOfTrees);
        System.out.printf("Sem Flyweight:   ~%.1f bytes/árvore%n", (double) memoriaSemFlyweight / numberOfTrees);
    }
}