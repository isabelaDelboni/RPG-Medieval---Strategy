import Personagens.*;
import Armas.*;
import Batalha.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Personagem guerreiro = new Guerreiro("Isa_Guerreira");
        Personagem mago = new Mago("Isa_Maga");
        Personagem paladino = new Paladino("Isa_Paladina");

        Personagem goblin = new Guerreiro("Goblin Guerreiro");
        Personagem xama = new Mago("Xamã Goblin");

        Arma espada = new EspadaLonga();
        Arma cajado = new CajadoArcano();
        Arma martelo = new MarteloSagrado();
        Arma machado = new MachadoGuerra();

        guerreiro.equipar(espada);
        mago.equipar(cajado);
        paladino.equipar(martelo);
        goblin.equipar(machado);
        xama.equipar(cajado);

        List<Personagem> timeA = Arrays.asList(guerreiro, mago, paladino);
        List<Personagem> timeB = Arrays.asList(goblin, xama);

        Batalha batalha = new Batalha(timeA, timeB);
        batalha.rodar();
    }
}
