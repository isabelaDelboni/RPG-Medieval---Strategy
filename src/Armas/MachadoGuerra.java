package Armas;

import Personagens.Personagem;
import Batalha.Batalha;
import Batalha.Narrador;
import Efeitos.Atordoado;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;


public class MachadoGuerra extends ArmaBase {
    public MachadoGuerra() {
        super("Machado de Guerra", 18, 5);
    }

    @Override
    public boolean podeUsar(Personagem p) {
        return p.forca >= 15;
    }

    @Override
    public void usar(Personagem p, List<Personagem> alvos, Batalha b) {
        Personagem alvo = escolherAlvo(alvos);
        if (alvo == null) return;

        Narrador.anunciar(p.nome + " acerta um Golpe Esmagador em " + alvo.nome + "!");
        alvo.receberDanoBruto(danoBase());

        if (ThreadLocalRandom.current().nextInt(100) < 25) {
            alvo.adicionarEfeito(new Atordoado(1));
        }
    }

    private Personagem escolherAlvo(List<Personagem> inimigos) {
        return inimigos.stream().filter(Personagem::estaVivo).findFirst().orElse(null);
    }
}
