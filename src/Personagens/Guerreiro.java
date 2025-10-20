package Personagens;

import Batalha.Narrador;

public class Guerreiro extends Personagem {
    public Guerreiro(String nome) {
        super(nome, 120, 50, 15, 8, 5);
    }

    @Override
    public void receberDanoBruto(int dano) {
        int reduzido = (int) (dano * 0.8);
        Narrador.anunciar(nome + " (Pele Dura) reduz dano para " + reduzido);
        super.receberDanoBruto(reduzido);
    }
}
