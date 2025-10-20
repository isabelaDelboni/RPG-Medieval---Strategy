package Armas;

import Personagens.Personagem;
import Batalha.Batalha;
import Batalha.Narrador;
import Efeitos.Queimadura;
import java.util.List;

// Martelo Sagrado: híbrido força/inteligência
public class MarteloSagrado extends ArmaBase {
    public MarteloSagrado() {
        super("Martelo Sagrado", 14, 20);
    }

    @Override
    public boolean podeUsar(Personagem p) {
        return p.forca >= 10 && p.inteligencia >= 10;
    }

    @Override
    public void usar(Personagem p, List<Personagem> alvos, Batalha b) {
        Personagem alvo = escolherAlvo(alvos);
        if (alvo == null) return;

        Narrador.anunciar(p.nome + " invoca o poder divino e golpeia " + alvo.nome + "!");
        alvo.receberDanoBruto(danoBase());
        alvo.adicionarEfeito(new Queimadura(1, 5));
    }

    private Personagem escolherAlvo(List<Personagem> inimigos) {
        return inimigos.stream().filter(Personagem::estaVivo).findFirst().orElse(null);
    }
}
