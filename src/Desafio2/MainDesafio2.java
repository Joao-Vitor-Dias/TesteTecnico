package Desafio2;

import Desafio2.model.Bicicleta;
import Desafio2.model.Carro;
import Desafio2.model.Moto;
import Desafio2.model.Veiculo;
import Desafio2.service.RegistroVeiculo;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MainDesafio2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        List<Veiculo> veiculos = new ArrayList<>();

        for (int i = 0; i < 2 ; i++) {

            System.out.println("Escolha dois veiculos que deseja criar");
            System.out.println("1 - Carro");
            System.out.println("2 - Moto");
            System.out.println("3 - Bicicleta");
            int op = sc.nextInt();

            System.out.println("Agora escolha o nome do veiculo: ");
            String nome = sc.next();
            System.out.println("Agora a velocidade: ");
            double velocidade = sc.nextDouble();

            RegistroVeiculo registroVeiculo = new RegistroVeiculo();

            veiculos.add(registroVeiculo.verificarRegistro(op, nome, velocidade));

        }

        sc.close();

        for (Veiculo veiculo:veiculos){
            System.out.println("========================");
            System.out.println(veiculo.getNome());
            System.out.println(veiculo.getVelocidade());
            veiculo.mover();

        }

    }

}
