package Armas;

public abstract class ArmaBase implements Arma {
    protected String nome;
    protected int dano;
    protected int custoMana;

    public ArmaBase(String nome, int dano, int custoMana) {
        this.nome = nome;
        this.dano = dano;
        this.custoMana = custoMana;
    }

    public String nome() { return nome; }
    public int danoBase() { return dano; }
    public int custoMana() { return custoMana; }
}
