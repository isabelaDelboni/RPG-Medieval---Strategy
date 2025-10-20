package Armas;

import Personagens.Personagem;
import Batalha.Batalha;
import java.util.List;

public interface Arma {
    String nome();
    int danoBase();
    int custoMana();
    boolean podeUsar(Personagem usuario);
    void usar(Personagem usuario, List<Personagem> alvos, Batalha batalha);
}
