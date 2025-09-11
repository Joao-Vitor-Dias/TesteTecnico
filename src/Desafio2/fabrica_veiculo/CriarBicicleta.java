package Desafio2.fabrica_veiculo;

import Desafio2.model.Bicicleta;
import Desafio2.model.Veiculo;

public class CriarBicicleta implements FabricaVeiculo{


    @Override
    public Veiculo criarVeiculo(String nome, double velocidade) {
        return new Bicicleta(nome,velocidade);
    }

}
