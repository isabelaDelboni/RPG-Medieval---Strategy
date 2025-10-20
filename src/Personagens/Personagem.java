package Personagens;

import Armas.Arma;
import Batalha.Batalha;
import Efeitos.*;
import Batalha.Narrador;
import java.util.*;

public abstract class Personagem {
    public String nome;
    public int vidaMax, vidaAtual;
    public int manaMax, manaAtual;
    public int forca, destreza, inteligencia;
    public Arma armaEquipada;
    public List<EfeitoStatus> efeitos = new ArrayList<>();
    protected Random rng = new Random();

    public Personagem(String nome, int vida, int mana, int forca, int destreza, int inteligencia) {
        this.nome = nome;
        this.vidaMax = vida;
        this.vidaAtual = vida;
        this.manaMax = mana;
        this.manaAtual = mana;
        this.forca = forca;
        this.destreza = destreza;
        this.inteligencia = inteligencia;
    }

    public boolean estaVivo() { return vidaAtual > 0; }

    public void adicionarEfeito(EfeitoStatus e) {
        e.aoAplicar(this);
        efeitos.add(e);
    }

    public void inicioDeTurno() {
        List<EfeitoStatus> copia = new ArrayList<>(efeitos);
        for (EfeitoStatus e : copia) {
            e.noInicioTurno(this);
            if (e.expirou()) efeitos.remove(e);
        }
    }

    public void fimDeTurno() {
        List<EfeitoStatus> copia = new ArrayList<>(efeitos);
        for (EfeitoStatus e : copia) {
            e.noFimTurno(this);
            if (e.expirou()) efeitos.remove(e);
        }
    }

    public void receberDanoBruto(int dano) {
        vidaAtual -= dano;
        if (vidaAtual < 0) vidaAtual = 0;
        Narrador.anunciar(nome + " perde " + dano + " de vida (" + vidaAtual + "/" + vidaMax + ")");
    }

    public void atacar(List<Personagem> inimigos, Batalha batalha) {
        if (armaEquipada == null) {
            Narrador.anunciar(nome + " ataca com as mãos!");
            inimigos.get(0).receberDanoBruto(3);
            return;
        }
        if (!armaEquipada.podeUsar(this)) {
            Narrador.anunciar(nome + " tenta usar " + armaEquipada.nome() + " mas não tem atributo suficiente.");
            return;
        }
        if (manaAtual < armaEquipada.custoMana()) {
            Narrador.anunciar(nome + " está sem mana!");
            return;
        }
        manaAtual -= armaEquipada.custoMana();
        armaEquipada.usar(this, inimigos, batalha);
    }

    public void equipar(Arma arma) {
        if (!arma.podeUsar(this)) {
            Narrador.anunciar(nome + " não pode equipar " + arma.nome() + ".");
            return;
        }
        armaEquipada = arma;
        Narrador.anunciar(nome + " equipou " + arma.nome() + ".");
    }

    public void regenerarNoFim() {}
}
