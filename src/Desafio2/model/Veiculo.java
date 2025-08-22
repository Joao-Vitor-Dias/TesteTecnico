package Desafio2.model;



public abstract class Veiculo {

    private String nome;
    private double velocidade;

    public Veiculo(String nome, double velocidade) {
    }

    public abstract void mover();


    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getVelocidade() {
        return velocidade;
    }

    public void setVelocidade(double velocidade) {
        this.velocidade = velocidade;
    }
}
