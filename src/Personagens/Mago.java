package Personagens;

import Batalha.Narrador;

public class Mago extends Personagem {
    public Mago(String nome) {
        super(nome, 70, 150, 5, 7, 18);
    }

    @Override
    public void regenerarNoFim() {
        manaAtual += 10;
        if (manaAtual > manaMax) manaAtual = manaMax;
        Narrador.anunciar(nome + " regenera 10 de mana (" + manaAtual + "/" + manaMax + ")");
    }
}
