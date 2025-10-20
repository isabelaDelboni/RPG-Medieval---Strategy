package Efeitos;

import Personagens.Personagem;
import Batalha.Narrador;

public class Atordoado extends EfeitoStatus {
    public Atordoado(int turnos) {
        super("Atordoado", turnos);
    }

    @Override
    public void aoAplicar(Personagem alvo) {
        Narrador.anunciar(alvo.nome + " ficou atordoado por " + turnosRestantes + " turno(s)!");
    }
}
