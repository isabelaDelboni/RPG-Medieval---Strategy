package Armas;

import Personagens.Personagem;
import Batalha.Batalha;
import Batalha.Narrador;
import Efeitos.Queimadura;
import java.util.List;

// Cajado Arcano: bola de fogo com queimadura
public class CajadoArcano extends ArmaBase {
    public CajadoArcano() {
        super("Cajado Arcano", 8, 25);
    }

    @Override
    public boolean podeUsar(Personagem p) {
        return p.inteligencia >= 12;
    }

    @Override
    public void usar(Personagem p, List<Personagem> alvos, Batalha b) {
        Personagem alvo = escolherAlvo(alvos);
        if (alvo == null) return;

        Narrador.anunciar(p.nome + " conjura uma Bola de Fogo em " + alvo.nome + "!");
        alvo.receberDanoBruto(danoBase());
        alvo.adicionarEfeito(new Queimadura(2, 10));
    }

    private Personagem escolherAlvo(List<Personagem> inimigos) {
        return inimigos.stream().filter(Personagem::estaVivo).findFirst().orElse(null);
    }
}
