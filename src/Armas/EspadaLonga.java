package Armas;

import Personagens.Personagem;
import Batalha.Batalha;
import Batalha.Narrador;
import Efeitos.Sangramento;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class EspadaLonga extends ArmaBase {
    public EspadaLonga() {
        super("Espada Longa", 15, 0);
    }

    @Override
    public boolean podeUsar(Personagem p) {
        return p.forca >= 10;
    }

    @Override
    public void usar(Personagem p, List<Personagem> alvos, Batalha b) {
        Personagem alvo = b.alguemVivo(alvos) ? escolherAlvo(alvos) : null;
        if (alvo == null) return;

        int dano = danoBase();
        Narrador.anunciar(p.nome + " desfere um Corte Profundo em " + alvo.nome + " causando " + dano + " de dano!");
        alvo.receberDanoBruto(dano);

        if (ThreadLocalRandom.current().nextInt(100) < 30) {
            alvo.adicionarEfeito(new Sangramento(3, 5));
            Narrador.anunciar("O golpe abriu um ferimento! " + alvo.nome + " está sangrando.");
        }
    }

    private Personagem escolherAlvo(List<Personagem> inimigos) {
        return inimigos.stream().filter(Personagem::estaVivo).findFirst().orElse(null);
    }
}
