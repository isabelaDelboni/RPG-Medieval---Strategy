package Armas;

import Personagens.Personagem;
import Batalha.Batalha;
import Batalha.Narrador;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

// Adaga Sombria: ataque furtivo
public class AdagaSombria extends ArmaBase {
    public AdagaSombria() {
        super("Adaga Sombria", 10, 10);
    }

    @Override
    public boolean podeUsar(Personagem p) {
        return p.destreza >= 12;
    }

    @Override
    public void usar(Personagem p, List<Personagem> alvos, Batalha b) {
        Personagem alvo = escolherAlvo(alvos);
        if (alvo == null) return;

        boolean furtivo = ThreadLocalRandom.current().nextInt(100) < 30;
        int dano = danoBase();
        if (furtivo) {
            dano *= 3;
            Narrador.anunciar("Ataque Furtivo! Dano triplicado!");
        }

        Narrador.anunciar(p.nome + " apunhala " + alvo.nome + " causando " + dano + " de dano!");
        alvo.receberDanoBruto(dano);
    }

    private Personagem escolherAlvo(List<Personagem> inimigos) {
        return inimigos.stream().filter(Personagem::estaVivo).findFirst().orElse(null);
    }
}
