package Desafio2.fabrica_veiculo;

import Desafio2.model.Carro;
import Desafio2.model.Veiculo;

public class CriarCarro implements FabricaVeiculo{


    @Override
    public Veiculo criarVeiculo(String nome, double velocidade) {
        return new Carro(nome,velocidade);
    }
}
