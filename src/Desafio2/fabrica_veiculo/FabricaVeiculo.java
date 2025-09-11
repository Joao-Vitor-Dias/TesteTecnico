package Desafio2.fabrica_veiculo;

import Desafio2.model.Veiculo;

public interface FabricaVeiculo {

    public Veiculo criarVeiculo(String nome, double velocidade);

}
