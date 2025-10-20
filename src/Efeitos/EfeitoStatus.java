package Efeitos;

import Personagens.Personagem;

public abstract class EfeitoStatus {
    protected String nome;
    protected int turnosRestantes;

    public EfeitoStatus(String nome, int turnos) {
        this.nome = nome;
        this.turnosRestantes = turnos;
    }

    public void aoAplicar(Personagem alvo) {}
    public void noInicioTurno(Personagem alvo) {}
    public void noFimTurno(Personagem alvo) { turnosRestantes--; }
    public boolean expirou() { return turnosRestantes <= 0; }
    public String getNome() { return nome; }
}
