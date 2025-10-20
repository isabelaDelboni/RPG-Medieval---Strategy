package Armas;

import Personagens.Personagem;
import Batalha.Batalha;
import Batalha.Narrador;
import java.util.List;

// Arco Élfico: ataque em área
public class ArcoElfico extends ArmaBase {
    public ArcoElfico() {
        super("Arco Élfico", 12, 15);
    }

    @Override
    public boolean podeUsar(Personagem p) {
        return p.destreza >= 8;
    }

    @Override
    public void usar(Personagem p, List<Personagem> alvos, Batalha b) {
        Narrador.anunciar(p.nome + " dispara uma Chuva de Flechas!");
        for (Personagem alvo : alvos) {
            if (!alvo.estaVivo()) continue;
            alvo.receberDanoBruto(danoBase());
        }
    }
}
