package Desafio2.fabrica_veiculo;

import Desafio2.model.Moto;
import Desafio2.model.Veiculo;

public class CriarMoto implements FabricaVeiculo{
    @Override
    public Veiculo criarVeiculo(String nome, double velocidade) {
        return new Moto(nome,velocidade);
    }
}
