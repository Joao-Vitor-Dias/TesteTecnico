package Desafio2.model;


public class Carro extends Veiculo{


    public Carro(String nome, double velocidade) {
        super(nome, velocidade);
    }

    @Override
    public void mover() {
        System.out.println( "Carro : Vruuummmm!");
    }
}
