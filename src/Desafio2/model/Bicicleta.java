package Desafio2.model;

public class Bicicleta extends Veiculo{

    public Bicicleta(String nome, double velocidade) {
        super(nome, velocidade);
    }

    @Override
    public void mover() {
        System.out.println("Bicicleta : Pedalando...");
    }

}
