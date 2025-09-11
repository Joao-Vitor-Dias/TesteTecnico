package Desafio2.service;

import Desafio2.fabrica_veiculo.CriarCarro;
import Desafio2.fabrica_veiculo.CriarMoto;
import Desafio2.fabrica_veiculo.FabricaVeiculo;
import Desafio2.model.Veiculo;

import java.util.HashMap;

public class RegistroVeiculo {

    private static HashMap<Integer, FabricaVeiculo> regitroVeiculos = new HashMap<>();

    static {

        regitroVeiculos.put(1, new CriarCarro());
        regitroVeiculos.put(2, new CriarMoto());
        regitroVeiculos.put(3, new CriarMoto());

    }

    public Veiculo verificarRegistro(int op, String nome, double velocidade){

        FabricaVeiculo fabricaVeiculo = regitroVeiculos.get(op);

        return fabricaVeiculo.criarVeiculo(nome,velocidade);

    }


}
