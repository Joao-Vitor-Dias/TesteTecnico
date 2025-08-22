package Desafio2.model;

public class Moto extends Veiculo{

    public Moto(String nome, double velocidade) {
        super(nome, velocidade);
    }

    @Override
    public void mover() {
        System.out.println("Moto : Movendo moto");
    }
}
