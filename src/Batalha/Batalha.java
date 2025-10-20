package Batalha;

import Personagens.Personagem;
import java.util.*;

public class Batalha {
    private List<Personagem> timeA;
    private List<Personagem> timeB;

    public Batalha(List<Personagem> a, List<Personagem> b) {
        this.timeA = a;
        this.timeB = b;
    }

    public void rodar() {
        int turno = 1;
        while (alguemVivo(timeA) && alguemVivo(timeB)) {
            Narrador.anunciar("=== TURNO " + turno + " ===");
            executarTurno(timeA, timeB);
            executarTurno(timeB, timeA);
            turno++;
        }
        Narrador.anunciar(alguemVivo(timeA) ? "Time A venceu!" : "Time B venceu!");
    }

    private void executarTurno(List<Personagem> atacantes, List<Personagem> inimigos) {
        for (Personagem p : atacantes) {
            if (!p.estaVivo()) continue;
            p.inicioDeTurno();
            p.atacar(inimigos, this);
            p.fimDeTurno();
            p.regenerarNoFim();
            if (!alguemVivo(inimigos)) break;
        }
    }

    public boolean alguemVivo(List<Personagem> time) {
        return time.stream().anyMatch(Personagem::estaVivo);
    }
}
