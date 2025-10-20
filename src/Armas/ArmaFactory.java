package Armas;

import java.util.Random;

// Fábrica simples pra gerar armas aleatórias ou específicas
public class ArmaFactory {
    private static final Random rng = new Random();

    public static Arma criarAleatoria() {
        int tipo = rng.nextInt(6);
        return switch (tipo) {
            case 0 -> new EspadaLonga();
            case 1 -> new ArcoElfico();
            case 2 -> new CajadoArcano();
            case 3 -> new MachadoGuerra();
            case 4 -> new AdagaSombria();
            default -> new MarteloSagrado();
        };
    }

    public static Arma criarPorNome(String nome) {
        return switch (nome.toLowerCase()) {
            case "espada" -> new EspadaLonga();
            case "arco" -> new ArcoElfico();
            case "cajado" -> new CajadoArcano();
            case "machado" -> new MachadoGuerra();
            case "adaga" -> new AdagaSombria();
            case "martelo" -> new MarteloSagrado();
            default -> null;
        };
    }
}
