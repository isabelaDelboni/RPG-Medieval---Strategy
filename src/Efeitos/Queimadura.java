package Efeitos;

import Personagens.Personagem;
import Batalha.Narrador;

public class Queimadura extends EfeitoStatus {
    private int danoPorTurno;

    public Queimadura(int turnos, int dano) {
        super("Queimadura", turnos);
        this.danoPorTurno = dano;
    }

    @Override
    public void noInicioTurno(Personagem alvo) {
        alvo.receberDanoBruto(danoPorTurno);
        Narrador.anunciar(alvo.nome + " sofre queimadura (" + danoPorTurno + " de dano).");
        turnosRestantes--;
    }
}
