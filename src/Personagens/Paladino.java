package Personagens;

import Batalha.Narrador;

public class Paladino extends Personagem {
    public Paladino(String nome) {
        super(nome, 110, 100, 12, 10, 10);
    }

    @Override
    public void regenerarNoFim() {
        manaAtual += 5;
        if (manaAtual > manaMax) manaAtual = manaMax;
        Narrador.anunciar(nome + " canaliza fé e regenera mana (" + manaAtual + "/" + manaMax + ")");
    }
}
