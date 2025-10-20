package Personagens;

import java.util.Random;

public class Arqueiro extends Personagem {
    public Arqueiro(String nome) {
        super(nome, 90, 80, 8, 15, 7);
    }

    @Override
    public void receberDanoBruto(int dano) {
        if (new Random().nextInt(100) < 25) {
            System.out.println(nome + " esquivou!");
        } else super.receberDanoBruto(dano);
    }
}
