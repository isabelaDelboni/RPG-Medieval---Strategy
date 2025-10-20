package Efeitos;

import Personagens.Personagem;
import Batalha.Narrador;

public class Sangramento extends EfeitoStatus {
    private int danoPorTurno;

    public Sangramento(int turnos, int dano) {
        super("Sangramento", turnos);
        this.danoPorTurno = dano;
    }

    @Override
    public void noInicioTurno(Personagem alvo) {
        alvo.receberDanoBruto(danoPorTurno);
        Narrador.anunciar(alvo.nome + " sangra (" + danoPorTurno + " de dano).");
        turnosRestantes--;
    }
}
